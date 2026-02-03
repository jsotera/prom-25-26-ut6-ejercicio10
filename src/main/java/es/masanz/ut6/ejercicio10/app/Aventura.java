package es.masanz.ut6.ejercicio10.app;

import es.masanz.ut6.ejercicio10.dao.InventarioDao;
import es.masanz.ut6.ejercicio10.gui.InventarioGUI;
import es.masanz.ut6.ejercicio10.model.Item;

import java.util.List;

public class Aventura {

    private int ciclos;

    public Aventura(int ciclos) {
        this.ciclos = ciclos;
    }

    public void empezar(){
        InventarioDao.inicializarInventario();
        for (int i = 0; i < ciclos; i++) {
            irDeAventura();
        }
    }

    public void irDeAventura(){
        agregarItems();
        perderItems();
        mostrarInventario();
    }

    private void mostrarInventario() {
        List<Item> items = InventarioDao.obtenerItems();
        for (Item item : items) {
            InventarioGUI.mostrarItem(item);
        }
    }

    private void agregarItems() {
        Item itemRandom = generarItem();
        InventarioGUI.mostrarItem(itemRandom);
        InventarioDao.agregarItem(itemRandom);
    }

    private void perderItems() {
        // TODO: Obtener item de inventario y restarlo
        Item item = new Item();
        InventarioGUI.mostrarItem(item);
        InventarioDao.eliminarItem(item);
    }

    private Item generarItem() {
        // TODO: generar un item aleatorio con una cantidad aleatoria
        return null;
    }

}
