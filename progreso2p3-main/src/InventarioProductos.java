import javax.swing.*;
import java.util.ArrayList;

public class InventarioProductos {
    //Unicamente se debe usar ArrayList
    //Escriba los nombres de los Autores
    //Autor1: Gamboa Johan
    //Autor2: Mullo Emily

    private ArrayList<Producto> lista;

    public InventarioProductos(){
        lista = new ArrayList<>();

        lista.add(new Producto(2, "Dona", "Comida", 44, 12.6f));
        lista.add(new Producto(5, "Pantalon", "Ropa", 8, 52.2f));
        lista.add(new Producto(10, "Pelota", "Juguetes", 9, 146f));
        lista.add(new Producto(1, "Pastel", "Comida", 87, 12f));
        lista.add(new Producto(3, "Camisa", "Ropa", 4, 1.8f));
        lista.add(new Producto(12, "Carro", "Juguetes", 5, 16f));
    }

    public void agregar(int id, Producto producto){
        for(Producto p:lista){
            if(p.getId() == id){
                JOptionPane.showMessageDialog(null, "Ya existe un producto con esa id");
            }
        }
        lista.add(producto);
    }

    public void ordenarId(){
        Producto aux;
        int j;
        for(int i = 1; i <= lista.size(); i++){
            aux = lista.get(i);
            j = i -1;
            while(j >= 0 && aux.getId() < lista.get(j).getId()){
                lista.set(j-1,lista.get(j));
            }
            lista.set(j+1,aux);
        }
    }

    public void ordenarPrecio(){
        for(int i = 0;i < lista.size()-1;i++){
            for(int j = 0; j<lista.size()-1;j++){
                if(lista.get(j).getPrecio() > lista.get(j+1).getPrecio()){
                    Producto aux = lista.get(j);
                    lista.set(j, lista.get(j+1));
                    lista.set(j+1, aux);
                }
            }
        }
    }

    public void editar(int id, Producto p){
        int c = buscarId(id);
        if(c != -1){
            lista.set(c, p);
            JOptionPane.showMessageDialog(null, "Producto editado exitosamente");
            return;
        }
        JOptionPane.showMessageDialog(null, "No existe un producto con ese id");
    }

    public int buscarId(int id){
        for(int i = 0; i < lista.size(); i++){
            if(lista.get(i).getId() == id){
                return i;
            }
        }
        return -1;
    }

    public int buscarNombre(String nombre){
        for(int i = 0; i < lista.size(); i++){
            if(lista.get(i).getNombre().equalsIgnoreCase(nombre)){
                return i;
            }
        }
        JOptionPane.showMessageDialog(null, "No existe producto con ese nombre");
        return -1;
    }



    public ArrayList<Producto> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Producto> lista) {
        this.lista = lista;
    }
}
