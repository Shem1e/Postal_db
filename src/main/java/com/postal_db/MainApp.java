package com.postal_db;

import com.postal_db.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.io.PrintStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.*;

public class MainApp {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        try (SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory()) {
            seedDatabase(sessionFactory);
            List<ShipmentInfoDTO> rows = loadDenormalizedRows(sessionFactory);

            System.out.println("\n=== Початкова таблиця (1НФ), рядків: " + rows.size() + " ===");
            System.out.println("Номер відправлення | Дата приймання | Відділення | Адреса відділення | Послуга | Одиниця тарифікації | Кількість | Погоджена ціна, грн | Телефони для сповіщення");
            for (ShipmentInfoDTO row : rows) {
                System.out.println(row);
            }
        }
    }

    private static void seedDatabase(SessionFactory sessionFactory) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();

            // 1. Відділення (2 рядки)
            Branch b1 = new Branch("Черкаси-1", "Черкаси, вул. Байди Вишневецького, 32");
            Branch b2 = new Branch("Черкаси-5", "Черкаси, вул. Надпільна, 24");
            session.persist(b1);
            session.persist(b2);

            // 2. Послуги (4 рядки)
            ServiceItem srv1 = new ServiceItem("Пакування в коробку", "коробка");
            ServiceItem srv2 = new ServiceItem("Паперова копія опису", "копія");
            ServiceItem srv3 = new ServiceItem("Додатковий шар захисту", "шар");
            ServiceItem srv4 = new ServiceItem("Повідомлення про вручення", "повідомлення");
            session.persist(srv1);
            session.persist(srv2);
            session.persist(srv3);
            session.persist(srv4);

            // 3. Відправлення (5 рядків)
            Shipment s1 = new Shipment(10001, LocalDate.of(2026, 9, 2), b1);
            Shipment s2 = new Shipment(10002, LocalDate.of(2026, 9, 3), b2);
            Shipment s3 = new Shipment(10003, LocalDate.of(2026, 9, 4), b1);
            Shipment s4 = new Shipment(10004, LocalDate.of(2026, 9, 5), b2);
            Shipment s5 = new Shipment(10005, LocalDate.of(2026, 9, 6), b1);
            session.persist(s1);
            session.persist(s2);
            session.persist(s3);
            session.persist(s4);
            session.persist(s5);

            // 4. Послуги відправлень (12 рядків)
            List<ShipmentService> shipmentServices = List.of(
                    new ShipmentService(s1, srv1, 1, new BigDecimal("40.00")),
                    new ShipmentService(s1, srv2, 1, new BigDecimal("40.00")),
                    new ShipmentService(s1, srv3, 1, new BigDecimal("40.00")),
                    new ShipmentService(s1, srv4, 1, new BigDecimal("40.00")),
                    new ShipmentService(s2, srv2, 1, new BigDecimal("5.00")),
                    new ShipmentService(s2, srv3, 2, new BigDecimal("15.00")),
                    new ShipmentService(s2, srv1, 1, new BigDecimal("40.00")),
                    new ShipmentService(s3, srv1, 1, new BigDecimal("40.00")),
                    new ShipmentService(s4, srv3, 2, new BigDecimal("15.00")),
                    new ShipmentService(s4, srv4, 1, new BigDecimal("20.00")),
                    new ShipmentService(s5, srv1, 1, new BigDecimal("45.00")),
                    new ShipmentService(s5, srv3, 3, new BigDecimal("5.00"))
            );
            for (ShipmentService ss : shipmentServices) {
                session.persist(ss);
            }

            // 5. Телефони відправлень (8 рядків)
            List<ShipmentPhone> phones = List.of(
                    new ShipmentPhone(s1, "+380500001001"),
                    new ShipmentPhone(s1, "+380670001001"),
                    new ShipmentPhone(s2, "+380500001002"),
                    new ShipmentPhone(s3, "+380500001003"),
                    new ShipmentPhone(s3, "+380670001003"),
                    new ShipmentPhone(s4, "+380500001004"),
                    new ShipmentPhone(s5, "+380500001005"),
                    new ShipmentPhone(s5, "+380670001005")
            );
            for (ShipmentPhone sp : phones) {
                session.persist(sp);
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }

    private static List<ShipmentInfoDTO> loadDenormalizedRows(SessionFactory sessionFactory) {
        try (Session session = sessionFactory.openSession()) {
            List<ShipmentService> serviceRows = session.createQuery(
                    "SELECT ss FROM ShipmentService ss " +
                    "JOIN FETCH ss.shipment s " +
                    "JOIN FETCH s.branch b " +
                    "JOIN FETCH ss.service srv " +
                    "ORDER BY s.shipmentNumber, srv.serviceName",
                    ShipmentService.class
            ).getResultList();

            List<ShipmentPhone> phoneRows = session.createQuery(
                    "SELECT p FROM ShipmentPhone p " +
                    "ORDER BY p.id.shipmentNumber, p.id.phone",
                    ShipmentPhone.class
            ).getResultList();

            Map<Integer, List<String>> phonesByShipment = new LinkedHashMap<>();
            for (ShipmentPhone sp : phoneRows) {
                phonesByShipment
                        .computeIfAbsent(sp.getId().getShipmentNumber(), k -> new ArrayList<>())
                        .add(sp.getId().getPhone());
            }

            List<ShipmentInfoDTO> result = new ArrayList<>();
            for (ShipmentService ss : serviceRows) {
                Shipment s = ss.getShipment();
                Branch b = s.getBranch();
                ServiceItem srv = ss.getService();
                String joinedPhones = String.join(
                        "; ",
                        phonesByShipment.getOrDefault(s.getShipmentNumber(), Collections.emptyList())
                );
                result.add(new ShipmentInfoDTO(
                        s.getShipmentNumber(),
                        s.getAcceptanceDate(),
                        b.getBranchName(),
                        b.getAddress(),
                        srv.getServiceName(),
                        srv.getBillingUnit(),
                        ss.getQuantity(),
                        ss.getAgreedPrice(),
                        joinedPhones
                ));
            }
            return result;
        }
    }
}