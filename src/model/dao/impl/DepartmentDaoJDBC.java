package model.dao.impl;

import BancoDB.DB;
import BancoDB.DbException;
import model.dao.DepartmentDao;
import model.entities.Department;
import model.entities.Seller;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DepartmentDaoJDBC implements DepartmentDao {
    private Connection conn;

    public DepartmentDaoJDBC(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Department department) {
        PreparedStatement st = null;

        try{
            st = conn.prepareStatement(
                    "INSERT INTO department " +
                            "(Name)  " +
                            "VALUES (?) ",Statement.RETURN_GENERATED_KEYS
            );

            st.setString(1,department.getName());
            int rowsAffected = st.executeUpdate();

            if (rowsAffected > 0){
                ResultSet rs = st.getGeneratedKeys();
                if (rs.next()){
                    int id  = rs.getInt(1);
                    department.setId(id);
                }
                DB.closeResultSet(rs);
            }else {
                throw new DbException("Unexpected error! No row affected!");
            }

        }catch (SQLException e){
            throw new DbException(e.getMessage());

        }finally {
            DB.closeStatement(st);

        }
    }

    @Override
    public void update(Department department) {
        PreparedStatement st = null;

        try{
            st = conn.prepareStatement(
                    "UPDATE department  " +
                            "SET Name = ? " +
                            "WHERE Id = ? ", Statement.RETURN_GENERATED_KEYS
            );

            st.setString(1,department.getName());
            st.setInt(2,department.getId());

            st.executeUpdate();

        }catch (SQLException e){
            throw new DbException(e.getMessage());

        }finally {
            DB.closeStatement(st);

        }
    }

    @Override
    public Department findById(Integer id) {

        PreparedStatement st = null;
        ResultSet rs = null;

        try{
            st = conn.prepareStatement(
                    "SELECT * FROM department WHERE Id = ? "
            );

            st.setInt(1,id);
            rs = st.executeQuery();

            if (rs.next()){
                Department dep = new Department();

                dep.setId(rs.getInt("Id"));
                dep.setName(rs.getString("Name"));

                return dep;
            }

        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }

        return null;
    }

    @Override
    public void deleteById(Integer id) {
        PreparedStatement st = null;
        try{
            st = conn.prepareStatement("DELETE FROM department WHERE id = ?");

            st.setInt(1,id);

            int rowsAffected = st.executeUpdate();

            if(rowsAffected == 0){
                System.out.println("Unexpected error! No row affected!");
            }else{
                System.out.println("Department deleted");
            }

        }catch (SQLException e){
            throw new DbException(e.getMessage());
        }finally {
            DB.closeStatement(st);
        }
    }

    @Override
    public List<Department> findAll() {

        PreparedStatement st = null;
        ResultSet rs = null;

        try{
            st = conn.prepareStatement(
                    "SELECT *" +
                            "FROM department ORDER BY Name "
            );


            rs = st.executeQuery();

            List<Department> list = new ArrayList<>();

            while(rs.next()){
                Department department = new Department();
                department.setId(rs.getInt("Id"));
                department.setName(rs.getString("Name"));
                list.add(department);
            }
            return list;
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }
    }
}
