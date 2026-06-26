-- SQL Script to insert answers for categories (at least 2 per each letter A-Z)
-- Categories: 1: Country, 2: City, 3: State, 4: Car, 5: Company
-- Table: Answers (category_id, answer, points)

-- ==========================================
-- CATEGORY 1: Country (A-Z, 2 per letter)
-- ==========================================
INSERT INTO Answers (category_id, answer, points) VALUES
(1, 'Argentina', 10), (1, 'Australia', 10),
(1, 'Belgium', 10), (1, 'Brazil', 10),
(1, 'Canada', 10), (1, 'China', 10),
(1, 'Denmark', 10), (1, 'Dominica', 10),
(1, 'Egypt', 10), (1, 'Estonia', 10),
(1, 'France', 10), (1, 'Finland', 10),
(1, 'Germany', 10), (1, 'Greece', 10),
(1, 'Hungary', 10), (1, 'Honduras', 10),
(1, 'Italy', 10), (1, 'India', 10),
(1, 'Japan', 10), (1, 'Jordan', 10),
(1, 'Kenya', 10), (1, 'Kuwait', 10),
(1, 'Latvia', 10), (1, 'Lebanon', 10),
(1, 'Mexico', 10), (1, 'Monaco', 10),
(1, 'Netherlands', 10), (1, 'Norway', 10),
(1, 'Oman', 10), (1, 'Ottoman Empire', 10),
(1, 'Poland', 10), (1, 'Portugal', 10),
(1, 'Qatar', 10), (1, 'Qing Dynasty', 10),
(1, 'Romania', 10), (1, 'Russia', 10),
(1, 'Spain', 10), (1, 'Sweden', 10),
(1, 'Turkey', 10), (1, 'Thailand', 10),
(1, 'Ukraine', 10), (1, 'USA', 10),
(1, 'Vietnam', 10), (1, 'Venezuela', 10),
(1, 'Wales', 10), (1, 'Western Sahara', 10),
(1, 'Xiongnu Empire', 10), (1, 'Xhosa Kingdom', 10),
(1, 'Yemen', 10), (1, 'Yugoslavia', 10),
(1, 'Zimbabwe', 10), (1, 'Zambia', 10);

-- ==========================================
-- CATEGORY 2: City (A-Z, 2 per letter)
-- ==========================================
INSERT INTO Answers (category_id, answer, points) VALUES
(2, 'Amsterdam', 10), (2, 'Athens', 10),
(2, 'Berlin', 10), (2, 'Brussels', 10),
(2, 'Cairo', 10), (2, 'Chicago', 10),
(2, 'Dublin', 10), (2, 'Dallas', 10),
(2, 'Edinburgh', 10), (2, 'Essen', 10),
(2, 'Frankfurt', 10), (2, 'Florence', 10),
(2, 'Geneva', 10), (2, 'Glasgow', 10),
(2, 'Helsinki', 10), (2, 'Houston', 10),
(2, 'Istanbul', 10), (2, 'Indianapolis', 10),
(2, 'Jakarta', 10), (2, 'Jerusalem', 10),
(2, 'Kiev', 10), (2, 'Kyoto', 10),
(2, 'London', 10), (2, 'Lisbon', 10),
(2, 'Madrid', 10), (2, 'Munich', 10),
(2, 'New York', 10), (2, 'Nice', 10),
(2, 'Oslo', 10), (2, 'Orlando', 10),
(2, 'Paris', 10), (2, 'Prague', 10),
(2, 'Quito', 10), (2, 'Quebec City', 10),
(2, 'Rome', 10), (2, 'Reykjavik', 10),
(2, 'Sydney', 10), (2, 'Seoul', 10),
(2, 'Tokyo', 10), (2, 'Toronto', 10),
(2, 'Utrecht', 10), (2, 'Ulaanbaatar', 10),
(2, 'Vienna', 10), (2, 'Venice', 10),
(2, 'Washington', 10), (2, 'Warsaw', 10),
(2, 'Xian', 10), (2, 'Xiamen', 10),
(2, 'Yokohama', 10), (2, 'Yaounde', 10),
(2, 'Zurich', 10), (2, 'Zagreb', 10);

-- ==========================================
-- CATEGORY 3: State (A-Z, 2 per letter)
-- ==========================================
INSERT INTO Answers (category_id, answer, points) VALUES
(3, 'Alabama', 10), (3, 'Alaska', 10),
(3, 'Bavaria', 10), (3, 'Bahia', 10),
(3, 'California', 10), (3, 'Colorado', 10),
(3, 'Delaware', 10), (3, 'Dagestan', 10),
(3, 'England', 10), (3, 'Emilia-Romagna', 10),
(3, 'Florida', 10), (3, 'Fujian', 10),
(3, 'Georgia', 10), (3, 'Guangdong', 10),
(3, 'Hawaii', 10), (3, 'Hessen', 10),
(3, 'Indiana', 10), (3, 'Idaho', 10),
(3, 'Jalisco', 10), (3, 'Johor', 10),
(3, 'Kansas', 10), (3, 'Kentucky', 10),
(3, 'Louisiana', 10), (3, 'Lombardy', 10),
(3, 'Michigan', 10), (3, 'Montana', 10),
(3, 'Nevada', 10), (3, 'New York', 10),
(3, 'Ohio', 10), (3, 'Oregon', 10),
(3, 'Pennsylvania', 10), (3, 'Punjab', 10),
(3, 'Queensland', 10), (3, 'Quebec', 10),
(3, 'Rhode Island', 10), (3, 'Rajasthan', 10),
(3, 'Saxony', 10), (3, 'Sichuan', 10),
(3, 'Texas', 10), (3, 'Tennessee', 10),
(3, 'Utah', 10), (3, 'Uttar Pradesh', 10),
(3, 'Virginia', 10), (3, 'Vermont', 10),
(3, 'Washington', 10), (3, 'Wyoming', 10),
(3, 'Xinjiang', 10), (3, 'Xizang', 10),
(3, 'Yukon', 10), (3, 'Yunnan', 10),
(3, 'Zurich', 10), (3, 'Zacatecas', 10);

-- ==========================================
-- CATEGORY 4: Car (A-Z, 2 per letter)
-- ==========================================
INSERT INTO Answers (category_id, answer, points) VALUES
(4, 'Audi', 10), (4, 'Aston Martin', 10),
(4, 'BMW', 10), (4, 'Bentley', 10),
(4, 'Chevrolet', 10), (4, 'Chrysler', 10),
(4, 'Dodge', 10), (4, 'Dacia', 10),
(4, 'Elfin', 10), (4, 'Eagle', 10),
(4, 'Ford', 10), (4, 'Ferrari', 10),
(4, 'GMC', 10), (4, 'Genesis', 10),
(4, 'Honda', 10), (4, 'Hyundai', 10),
(4, 'Infiniti', 10), (4, 'Isuzu', 10),
(4, 'Jaguar', 10), (4, 'Jeep', 10),
(4, 'Kia', 10), (4, 'Koenigsegg', 10),
(4, 'Lamborghini', 10), (4, 'Lexus', 10),
(4, 'Mazda', 10), (4, 'Mercedes', 10),
(4, 'Nissan', 10), (4, 'Noble', 10),
(4, 'Opel', 10), (4, 'Oldsmobile', 10),
(4, 'Porsche', 10), (4, 'Peugeot', 10),
(4, 'Qvale', 10), (4, 'Qoros', 10),
(4, 'Renault', 10), (4, 'Rolls-Royce', 10),
(4, 'Subaru', 10), (4, 'Suzuki', 10),
(4, 'Toyota', 10), (4, 'Tesla', 10),
(4, 'UAZ', 10), (4, 'Unic', 10),
(4, 'Volvo', 10), (4, 'Volkswagen', 10),
(4, 'Wuling', 10), (4, 'Wiesmann', 10),
(4, 'Xpeng', 10), (4, 'Xiali', 10),
(4, 'Yugo', 10), (4, 'Yamaha', 10),
(4, 'Zenvo', 10), (4, 'ZAZ', 10);

-- ==========================================
-- CATEGORY 5: Company (A-Z, 2 per letter)
-- ==========================================
INSERT INTO Answers (category_id, answer, points) VALUES
(5, 'Apple', 10), (5, 'Amazon', 10),
(5, 'Boeing', 10), (5, 'Bosch', 10),
(5, 'Coca-Cola', 10), (5, 'Cisco', 10),
(5, 'Dell', 10), (5, 'Disney', 10),
(5, 'eBay', 10), (5, 'Ericsson', 10),
(5, 'Facebook', 10), (5, 'Ford', 10),
(5, 'Google', 10), (5, 'General Electric', 10),
(5, 'Honda', 10), (5, 'Huawei', 10),
(5, 'Intel', 10), (5, 'IBM', 10),
(5, 'JPMorgan', 10), (5, 'Johnson & Johnson', 10),
(5, 'Kodak', 10), (5, 'Kellogg', 10),
(5, 'Lenovo', 10), (5, 'Lego', 10),
(5, 'Microsoft', 10), (5, 'McDonalds', 10),
(5, 'Netflix', 10), (5, 'Nike', 10),
(5, 'Oracle', 10), (5, 'Otis', 10),
(5, 'PepsiCo', 10), (5, 'Pfizer', 10),
(5, 'Qualcomm', 10), (5, 'Qantas', 10),
(5, 'Red Bull', 10), (5, 'Rolex', 10),
(5, 'Sony', 10), (5, 'Samsung', 10),
(5, 'Tesla', 10), (5, 'Toyota', 10),
(5, 'Uber', 10), (5, 'Unilever', 10),
(5, 'Visa', 10), (5, 'Volkswagen', 10),
(5, 'Walmart', 10), (5, 'Wendys', 10),
(5, 'Xerox', 10), (5, 'Xiaomi', 10),
(5, 'Yahoo', 10), (5, 'YouTube', 10),
(5, 'Zoom', 10), (5, 'Zara', 10);
