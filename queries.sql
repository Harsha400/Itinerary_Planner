select * from city;
select * from place;
select * from places;
select * from placetag;
select * from customer;
select * from plan;
select * from daysplan;
select * from placesplan;
select * from guides;
select * from local_services;
ALTER TABLE plan #ADD COLUMN CityID INT,
ADD CONSTRAINT city_fk FOREIGN KEY (CityID) REFERENCEs city(CityID);

select customer.Name, plan.planID from customer  
join plan on customer.CustomerID = plan.CustomerID;

select customer.Name, plan.planID from customer, plan  
where customer.CustomerID = plan.CustomerID;

select plan.NumOfDays, daysplan.Day, placesplan.DaysPlanID, placesplan.PlaceID from plan 
join daysplan on plan.planID = daysplan.planID
join placesplan on daysplan.DaysPlanID = placesplan.DaysPlanID
where plan.planID = 1;

insert into placesplan (DaysPlanID, PlaceID)
values (7, 3);

ALTER TABLE placesplan DROP COLUMN days_planid;
ALTER TABLE guides 
ADD COLUMN CityID INT, 
ADD CONSTRAINT fk_city 
FOREIGN KEY (CityID) REFERENCES city(CityID);


