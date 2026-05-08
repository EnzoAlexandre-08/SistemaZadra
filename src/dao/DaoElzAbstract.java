/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author u08059751107
 */
public abstract class DaoElzAbstract {
    public abstract void insert(Object object);
    public abstract Object list(int id);
    public abstract Object listAll();
}
