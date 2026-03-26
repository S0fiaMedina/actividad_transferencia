package org.universidad.view.base.table;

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
