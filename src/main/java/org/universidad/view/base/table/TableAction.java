package org.universidad.view.base.table;

/**
 * Interfaz que define las acciones a ejecutar al hacer clic en los botones de edición y eliminación en una tabla.
 * Permite implementar la lógica específica para cada acción, facilitando la interacción con los registros de la tabla.
 */
public interface TableAction {


    /**
     *  Accion a ejecutar al hacer click en el boton de editar
     * @param row la fila del registro a editar
     */
    void onEdit(int row);



    /**
     *  Accion a ejecutar al hacer click en el boton de eliminar
     * @param row la fila del registro a eliminar
     */
    void onDelete(int row);
}
