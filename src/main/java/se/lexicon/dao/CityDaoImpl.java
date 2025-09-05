package se.lexicon.dao;


import se.lexicon.model.City;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;



/**
 * Represents the implementation of CityDao for interacting with the 'city' table in the database.
 */
public class CityDaoImpl implements CityDao {
    // TODO: Needs completion
    private final Connection connection;
    public CityDaoImpl (Connection connection) {
        this.connection = connection;
    }

    @Override
    public Optional<City> findById(int id) {
        String selectById = "SELECT * FROM city WHERE ID = ?";

        try (PreparedStatement ps =  connection.prepareStatement(selectById)){
            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    City city = new City(
                            rs.getInt("ID"),
                            rs.getString("Name"),
                            rs.getString("CountryCode"),
                            rs.getString("District"),
                            rs.getInt("Population")
                    );
                    return Optional.of(city);
                }
                return Optional.empty();
                }

            }
        catch (SQLException e) {
            throw new RuntimeException("findById failed for id=" + id, e);

        }
    }

    @Override
    public List<City> findByCode (String code){
        List<City> cityList = new ArrayList<>();
        String selectByCode = "SELECT * FROM city WHERE CountryCode = ?";
        try(PreparedStatement ps = connection.prepareStatement(selectByCode)){
            ps.setString(1, code);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    cityList.add(new City(
                            rs.getInt("ID"),
                            rs.getString("Name"),
                            rs.getString("CountryCode"),
                            rs.getString("District"),
                            rs.getInt("Population")
                    ));

                    }

                }
            } catch (SQLException e) {
            throw new RuntimeException("findByCode failed for code=" + code, e);
            }
        return cityList;
        }

        @Override
        public List<City> findByName (String name){
            List<City> cityListByName = new ArrayList<>();
            String selectByName = "SELECT * FROM city WHERE Name = ?";

            try(PreparedStatement ps = connection.prepareStatement(selectByName)){
                ps.setString(1, name);
                try(ResultSet rs = ps.executeQuery()){
                    while (rs.next()){
                        cityListByName.add(new City(
                                rs.getInt("ID"),
                                rs.getString("Name"),
                                rs.getString("CountryCode"),
                                rs.getString("District"),
                                rs.getInt("Population")
                        ));
                    }

                }

            }
            catch (SQLException e) {
                throw new RuntimeException("findByName failed for code=" + name, e);
            }
            return cityListByName;
        }

        @Override
    public List<City> findAll(){
        List<City> cityAll = new ArrayList<>();
        String selectAll = "SELECT * FROM city";
        try(Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(selectAll)){
            while (rs.next()){
                cityAll.add(new City(
                        rs.getInt("ID"),
                        rs.getString("Name"),
                        rs.getString("CountryCode"),
                        rs.getString("District"),
                        rs.getInt("Population")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("findAll failed for ", e);
        }
        return cityAll;
        }

        @Override
        public City save(City city) {
        String sql = "INSERT INTO city (Name, CountryCode, District, Population) VALUES (?, ?, ?, ?)";

        try(PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1, city.getName());
            ps.setString(2, city.getCountryCode());
            ps.setString(3, city.getDistrict());
            ps.setInt(4, city.getPopulation());

            int rows = ps.executeUpdate();

            if(rows>0){
                try(ResultSet rs = ps.getGeneratedKeys()) {
                    if(rs.next()) {
                        city.setId(rs.getInt(1));
                    } else {
                        throw new RuntimeException("ID not returned");
                    }
                }
            } else {
                throw new RuntimeException("Insert failed: no rows affected");
            }
        }
        catch (SQLException e) {
            throw new RuntimeException("Error while saving city" + city.getName(), e);
        }
        return city;
        }

        @Override
    public void update(City city) {
        String sql = "UPDATE city SET Name = ?, CountryCode = ?, District = ?, Population = ? WHERE ID = ?";

        try(PreparedStatement ps = connection.prepareStatement(sql)){

            ps.setString(1, city.getName());
            ps.setString(2, city.getCountryCode());
            ps.setString(3, city.getDistrict());
            ps.setInt(4, city.getPopulation());
            ps.setInt(5, city.getId());

            int rows =  ps.executeUpdate();
            if (rows == 0) {
                throw new RuntimeException("Update failed: no city with id= " + city.getId());
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error while updating city: " + city.getName(), e);
        }

        }

        @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM city WHERE ID = ?";

        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, id);

            int rows =  ps.executeUpdate();
            if (rows == 0) {
                throw new RuntimeException("Delete failed: no city with id=" + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error while deleting city", e);
        }
        }
}
