package se.lexicon;

import se.lexicon.dao.CityDao;
import se.lexicon.dao.CityDaoImpl;
import se.lexicon.model.City;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;


/**
 * Represents the entry point of the application.
 */
public class Main {
    public static void main(String[] args) {
        // TODO: Needs completion
        try {
            Connection connection = DbConnection.getConnection();
            CityDao cityDao = new CityDaoImpl(connection);

            System.out.println("-----findById-----");
            Optional<City> cityById = cityDao.findById(101);
            System.out.println(cityById);

            System.out.println("-----findByCode-----");
            List<City> cityListByCode = cityDao.findByCode("ARG");
            for (City c : cityListByCode) {
                System.out.println(c);
            }
            System.out.println("-----findByName-----");
            List<City> cityListByName = cityDao.findByName("Victoria");
            for (City c : cityListByName) {
                System.out.println(c);
            }
            System.out.println("----- findAll  Limited output - 20 cities -----");
            List<City> cityFindAll = cityDao.findAll();
            // Limited output to the first 20 cities for readability
            List<City> first20 = cityFindAll.subList(0, Math.min(20, cityFindAll.size()));
            for (City c : first20) {
                System.out.println(c);
            }
            System.out.println("----- Save -----");
            City newCity = new City("LexiconTown", "SWE", "TestDistrict", 12345);
            cityDao.save(newCity);
            System.out.println("Inserted: " + newCity);

            System.out.println("----- Update -----");
            newCity.setPopulation(9999);
                cityDao.update(newCity);
            System.out.println(newCity);

            System.out.println("----- DeleteById -----");
            cityDao.deleteById(newCity.getId());
            System.out.println(cityDao.findById(newCity.getId()));


        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}





