#select * from places;
use places;
create table city(CityID int auto_increment primary key, CityName varchar(100), District varchar(30), State varchar(30)); 
create table place(PlaceID int auto_increment primary key, CityID int, foreign key (CityID) references city(CityID), PlaceName varchar(40), DurationReq int, EntryFee float);
create table placetag(TagID int auto_increment primary key, PlaceID int, foreign key (PlaceID) references place(PlaceID), TagName varchar(30));
create table customer(CustomerID int auto_increment primary key, Name varchar(50), Email varchar(100), PhoneNum varchar(14));
create table plan(planID int auto_increment primary key,CustomerID int, foreign key (customerID) references customer(CustomerID), NumOfDays int);
create table daysplan(DaysPlanID int auto_increment primary key, planID int, foreign key (planID) references plan(planID), Day int);
create table placesplan(PlacesPlanID int auto_increment primary key, DaysPlanID int, foreign key(DaysPlanID) references daysplan(DaysPlanID), PlaceID int, foreign key (PlaceID) references place(PlaceID));

insert into city (CityName, District, State) values ('Chennai', 'Chennai', 'Tamil Nadu'), ('Mumbai', 'Mumbai', 'Maharashtra');
insert into place (CityID, PlaceName, DurationReq, EntryFee) 
values (1, 'Marina Beach', 2, 0.0), 
(1, 'Guindy National Park', 3, 20.0),
(2, 'Gateway of India', 1, 0.0),
(2, 'Elephanta Caves', 2, 0.0);

insert into placetag (PlaceID, TagName) 
values (1, 'Beach'),
(2, 'Wildlife'),
(3, 'Historical'),
(4, 'Historical');

insert into customer(Name, Email, PhoneNum)
values ('Alice', 'alice@gmail.com', '+919876543210'),
('Ram', 'ram@gmail.com', '+919986543218'),
('Sri', 'sri@yahoo.com', '+919955543218');

insert into plan(CustomerID, NumOfDays, CityID)
values (1, 2, 1),
(1, 3, 1),
(2, 2, 2); 

insert into daysplan( planID, Day)
values (1, 1), (1, 2),
(2, 1), (2, 2), (2, 3),
(3, 1), (3, 2);

insert into placesplan(DaysPlanID, PlaceID)
values(1, 1), (2, 2),
(3, 3), (4, 4), (5, 2),
(6, 1), (7, 2);


insert into place (CityID, PlaceName, DurationReq, EntryFee) 
values (1, 'Birla Planetarium', 2, 60.0), 
(1, 'Valluvar Kottam', 1, 10.0);

insert into placetag (PlaceID, TagName) 
values (5, 'Museum'),
(6, 'Historical');

INSERT INTO place (CityID, PlaceName, DurationReq, EntryFee) VALUES
(1, 'Kapaleeshwarar Temple', 1, 0.0),
(1, 'Santhome Cathedral Basilica', 1, 0.0),
(1, 'Government Museum Chennai', 3, 50.0),
(1, 'DakshinaChitra', 4, 150.0),
(1, 'Elliot’s Beach', 2, 0.0),
(1, 'Arignar Anna Zoological Park', 5, 200.0),
(1, 'Cholamandal Artists Village', 2, 100.0),
(1, 'Theosophical Society', 2, 0.0),
(1, 'Madras War Cemetery', 1, 0.0),
(1, 'Semmozhi Poonga', 1, 15.0);

INSERT INTO placetag (PlaceID, TagName) VALUES
(7, 'Temple'),
(8, 'Church'),
(9, 'Museum'),
(10, 'Culture'),
(11, 'Beach'),
(12, 'Wildlife'),
(13, 'Art'),
(14, 'Nature'),
(15, 'Historical'),
(16, 'Park');

create table guides(guideid int auto_increment primary key, guidename varchar(100), phonenum varchar(30), email varchar(30), experience int, age int, languages varchar(150), price int); 
ALTER TABLE guides
ADD COLUMN cityid INT;

DESCRIBE place;



insert into guides(guidename, phonenum, email, experience, age, languages, price, CityID) values
('Makesh Gopalakrishnan','+91 XXXXXX7272','XXXXXXg@gmail.com',26,57,'English , German , Tamil , Malayalam',2850,1),
('SAM SREEDHARAN','91 XXXXXX2333','XXXXXXasonaltrip.com',25,46,'English , Hindi , French , Tamil , Malayalam',1500,1),
('Ashutosh Kukreti','91 XXXXXX1835','XXXXXXiseleiter@gmail.com',25,57,'English , German',2200,1),
('ACHINT KUMAR SINHA','+ 91 XXXXXX8158','XXXXXXsinha1@hotmail.com',24,47,'English , Hindi , Korean',3250,1),
('Jay Prakash Gupta','+91 XXXXXX6257','XXXXXXa236@gmail.com',24,52,'English , Hindi , Russian , Japanese',2200,1),
('Prajith K D','91 XXXXXX7744','XXXXXXtkerala@gmail.com',21,53,'English , Malayalam',1500,1);

#('DILEESH KUMAR V', '91 XXXXXX9012', 'XXXXXXh.southindiatl@gmail.com', 29, 52, 'English', 2850, 1);
#('Joyce Xavier Valiyaparambil','91 XXXXXX0158' ,'XXXXXXe@gmail.com', 30, 72, 'English , Hindi , Malayalam', 2200, 1),
#('Thirumalai Aspari Srinivasalu', '+91 XXXXXX5509', 'XXXXXXalaias16@gmail.com', 30, 66, 'English , French , Spanish , Tamil', 1500, 1);
#('Anoop Adhikary','91 XXXXXX0720' ,'XXXXXXoni@yahoo.com', 35, 65, 'English , Hindi , French , Spanish , Bengali', 2000, 1);


CREATE TABLE local_services (
    serviceid INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address TEXT,
    rating DECIMAL(2,1),
    phone VARCHAR(50),
    website VARCHAR(255),
    operating_hours VARCHAR(255),
    type VARCHAR(100),
    CityID int, foreign key (CityID) references city(CityID));
    
insert into local_services(name, address, rating, phone, website, operating_hours, type, CityID) values
(
  'Chozha Arts & Crafts',
  '28, S Mada St, Vinayaka Nagar Colony, Mylapore, Chennai, Tamil Nadu 600004, India',
  4.7,
  '+91 96772 07878',
  NULL,
  'Mon–Sun: 10 AM – 9 PM',
  'handicraft',
  1
),
(
  'SV Handicrafts and Pooja Stores',
  'New No. 60/14, Old No. 4/14, First Floor, Arcot Rd, Valasaravakkam, Chennai, Tamil Nadu 600087, India',
  4.7,
  '+91 98407 92072',
  'https://svhandicrafts.com/',
  'Mon: 10 AM – 8 PM, Tue: Closed, Wed–Sun: 10 AM – 8 PM',
  'handicraft',
  1
),
(
  'ANTIKRAFTS (Created for Creativity) Stationery Art Craft Gift Toys',
  '175, Justice Rathinavel Pandian Road, Golden George Nagar, Mogappair East, Nerkundram, Chennai, Tamil Nadu 600107, India',
  4.8,
  '+91 98846 80077',
  NULL,
  'Mon–Tue: 10:30 AM – 9:15 PM, Wed: 10:30 AM – 8 PM, Thu–Fri: Closed, Sat–Sun: 10:30 AM – 9:15 PM',
  'craft store',
  1
);

/*(
  'Central Cottage Industries',
  '672, Anna Salai, CIT Nagar East, Nandanam, Chennai, Tamil Nadu 600035, India',
  4.2,
  '+91 44 2433 0226',
  'http://www.cottageemporium.in/',
  'Mon–Sun: 10:30 AM – 7:30 PM',
  'craft store',
  1
),
(
  'Yes3 CraftBox - Fine Art Materials, Craft Supplies, Stationery, Party Decors, Unique Gifts & Toys',
  'Oil Mill Bus Stop, 198, Velachery Main Rd, Pallikaranai, Chennai, Tamil Nadu 600100, India',
  4.7,
  '+91 63839 33639',
  NULL,
  'Mon–Sun: 10 AM – 9:30 PM',
  'craft store',
  1
),
(
  'Ajanta Arts And Crafts',
  'Old No. 137, New No. 185, Anna Salai, Chennai, Tamil Nadu 600002, India',
  4.6,
  '+91 95000 40049',
  NULL,
  'Mon–Fri: 10 AM – 8 PM, Sat: 10 AM – 8 PM, Sun: Closed',
  'handicraft wholesaler',
  1
),
(
  'Mahalakshmi Handicrafts Padi Chennai',
  '5/8, Manickavasagar St, Jagadambika Nagar, Padi, Chennai, Tamil Nadu 600050, India',
  5.0,
  '+91 94459 62386',
  NULL,
  'Mon–Fri: 10 AM – 8 PM, Sat: 10 AM – 8 PM, Sun: Closed',
  'gift shop',
  1
),
(
  'SRUSHTI Handicrafts Emporium - Bronze Idols & Sculptures - Tanjore Paintings - Wood Carvings',
  'Ground Floor, Sudarsan Building, No. 82, Chamiers Rd, Alwarpet, Chennai, Tamil Nadu 600035, India',
  4.3,
  '+91 94442 33066',
  'https://www.srushtihandicrafts.com/',
  'Mon–Sun: 10:30 AM – 8:30 PM',
  'handicraft',
  1
);

(
  'TheCraftShop - Premium Craft Supply Store',
  '#25, First Floor, 29th Cross Street, Indira Nagar, Adyar, Chennai, Tamil Nadu 600020, India',
  4.7,
  '+91 94451 20510',
  'http://thecraftshop.in/',
  'Mon–Fri: 10 AM – 6 PM, Sat: 10 AM – 6 PM, Sun: Closed',
  'craft store',
  1
),
(
  'Smris Home decor, Indian Handicrafts & Gifts',
  'First Floor, bus stop, 2/98 D, Rajiv Gandhi Salai, near Sathyabama University signal, Semmencherry, Chennai, Tamil Nadu 600119, India',
  4.6,
  '+91 73388 62655',
  'https://www.smris.com/',
  'Mon–Sun: 10:30 AM – 9 PM',
  'handicraft, Boutique,Craft store,Furniture store,Gift shop',
  1
),
(
  'Cane and Bamboo',
  '45, Ethiraj Salai, Egmore, Chennai, Tamil Nadu 600008, India',
  4.6,
  '+91 44 2821 1649',
  'http://www.caneandbamboo.in/',
  'Mon–Fri: 10 AM – 6 PM, Sat: 10 AM – 6 PM, Sun: Closed',
  'handicraft, Craft store, Gift shop',
  1
),
(
  'Poompuhar Sales Showroom',
  'LIC Building Opp., No.108, Anna Salai, Chennai, Tamil Nadu 600002, India',
  4.3,
  '+91 44 2852 0624',
  'https://poompuhar.com/',
  'Mon–Fri: 10 AM – 8 PM, Sat: 10 AM – 8 PM, Sun: Closed',
  'handicraft',
  1
),
(
  'Magizh Handicrafts, ECR Chennai',
  '1st Floor, East Coast Rd, 1/30, Opp. Mercy Electronics, Valmiki Nagar, Raja Garden, Kottivakkam, Chennai, Tamil Nadu 600041, India',
  4.8,
  '+91 98113 86369',
  'https://www.magizhhandicrafts.com/',
  'Mon–Sun: 10 AM – 8 PM',
  'handicraft',
  1
);*/

#('Magizh Handicrafts, Ambattur Chennai','Chota Plaza, Mounasamy Madam St, Secretariat Colony, Venkatapuram, OT, Ambattur, Chennai, Tamil Nadu 600053, India',4.6,'+91 98113 86369','https://www.magizhhandicrafts.com/','Mon–Sun: 10 AM – 8 PM', 'handicraft', 1),
#('Adyar Handicrafts','27, N Mada St, near Arulmigu Marudeeswarar Temple, Kamaraj Nagar, Thiruvanmiyur, Chennai, Tamil Nadu 600041, India',4.9,  '+91 81228 32238',  'https://www.adyarhandicrafts.com/',  'Mon–Sun: 10 AM – 9 PM',  'handicraft',  1),
#(  'RAAJ HANDICRAFT',  '292, Mint St, Edapalaiyam, George Town, Chennai, Tamil Nadu 600003, India',  5.0,  '+91 98405 51222','http://raajhandicraft.in/',  'Mon–Sat: 10 AM – 8 PM, Sun: 9 AM – 2 PM',  'handicraft',  1),
#(  'Artisan''s',  '151, Agurchand Mansion, Anna Salai, Chennai, Tamil Nadu 600002, India',  4.6,  '+91 90030 21616',  'http://artisansindia.in/',  'Mon–Sat: 10:30 AM – 8 PM, Sun: Closed',  'craft store',  1),
#('VTI Chennai',  '(Old No.765), 180, Anna Salai, Chennai, Tamil Nadu 600002, India',  4.4,  '+91 91506 05333',  'https://vtiheritage.com/',  'Mon–Fri: 9:30 AM – 7:30 PM, Sat: 9:30 AM – 7:30 PM, Sun: 10:30 AM – 7 PM','handicraft',  1),
#('EARTH ARTS EMPORIUM (Government Registered)','S116 2nd Floor 3rd Phase, Spencer Plaza Mall, Anna Salai, Triplicane, Chennai, Tamil Nadu 600002, India',4.1,  '+91 98846 32128',  NULL,  'Mon–Wed: 10 AM – 8:30 PM, Thu: 10 AM – 2 AM, Fri–Sun: 10 AM – 8:30 PM',  'craft store',1);

#('Kalpa Druma', '72, Cathedral Rd, Chokkalingam Nagar, Gopalapuram, Chennai, Tamil Nadu 600086, India', 4.4, '+91 44 2811 7652', 'http://shopkalpadruma.com/', '10AM - 8PM', 'Craft store', 1);