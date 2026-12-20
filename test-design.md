# Лаб 16 — Тест дизайны хүснэгт (Хэсэг 1)

Спецификаци — TicketPricing.java-гийн Javadoc. Хүлээгдэх үр дүнг зөвхөн спецификациас тооцсон.

## 1. Equivalence partitioning — ангиуд

basePrice(age):

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|------|-----|------------------|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 <= age <= 5 | 0 |
| E3 | Хүүхэд | 6 <= age <= 17 | 5000 |
| E4 | Том хүн | 18 <= age <= 64 | 10000 |
| E5 | Ахмад | 65 <= age <= 120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

finalPrice(age, weekend, groupSize):

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|------|----------|-----------------|
| F1 | Ажлын өдөр | weekend = false | Нэмэгдэлгүй, суурь үнэ хэвээр |
| F2 | Амралтын өдөр | weekend = true | Суурь үнэ дээр 20% нэмэгдэл |
| F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F4 | Жижиг бүлэг | 1 <= groupSize <= 9 | Хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize >= 10 | Нэмэгдлийн дараах үнээс 15% хөнгөлөлт |

## 2. Boundary value analysis — зааг утгууд

| Зааг | Тестлэх утгууд | Яагаад |
|------|----------------|--------|
| -1 / 0 | -1, 0 | E1/E2: хүчингүй / багачууд |
| 5 / 6 | 5, 6 | E2/E3: 0₮ / 5000₮ |
| 17 / 18 | 17, 18 | E3/E4: 5000₮ / 10000₮ |
| 64 / 65 | 64, 65 | E4/E5: 10000₮ / 4000₮ |
| 120 / 121 | 120, 121 | E5/E6: 4000₮ / exception |
| groupSize 0 / 1 | 0, 1 | F3/F4: exception / хүчинтэй |
| groupSize 9 / 10 | 9, 10 | F4/F5: хөнгөлөлтгүй / 15% хөнгөлөлт |
| weekend | false, true | F1/F2: нэмэгдэлгүй / 20% нэмэгдэл |

## 3. Тестийн төлөвлөгөө

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|----|----------|------------------|-----------|
| T1 | basePrice(-1) | IllegalArgumentException | E1, зааг -1/0 |
| T2 | basePrice(0) | 0 | E2, зааг -1/0 |
| T3 | basePrice(5) | 0 | E2, зааг 5/6 |
| T4 | basePrice(6) | 5000 | E3, зааг 5/6 |
| T5 | basePrice(17) | 5000 | E3, зааг 17/18 |
| T6 | basePrice(18) | 10000 | E4, зааг 17/18 |
| T7 | basePrice(64) | 10000 | E4, зааг 64/65 |
| T8 | basePrice(65) | 4000 | E5, зааг 64/65 |
| T9 | basePrice(120) | 4000 | E5, зааг 120/121 |
| T10 | basePrice(121) | IllegalArgumentException | E6, зааг 120/121 |
| T11 | finalPrice(30, false, 1) | 10000 | E4 + F1 + F4, зааг 0/1 |
| T12 | finalPrice(30, true, 1) | 12000 | E4 + F2 + F4 |
| T13 | finalPrice(30, false, 9) | 10000 | F1 + F4, зааг 9/10 |
| T14 | finalPrice(30, false, 10) | 8500 | F1 + F5, зааг 9/10 |
| T15 | finalPrice(30, true, 9) | 12000 | F2 + F4, зааг 9/10 |
| T16 | finalPrice(30, true, 10) | 10200 | F2 + F5 (12000 * 85 / 100) |
| T17 | finalPrice(12, true, 1) | 6000 | E3 + F2 |
| T18 | finalPrice(70, true, 1) | 4800 | E5 + F2 |
| T19 | finalPrice(3, true, 10) | 0 | E2 + F2 + F5 |
| T20 | finalPrice(30, false, 0) | IllegalArgumentException | F3, зааг 0/1 |
| T21 | finalPrice(30, false, -1) | IllegalArgumentException | F3 |
