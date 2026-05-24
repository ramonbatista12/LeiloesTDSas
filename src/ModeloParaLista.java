/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author ramon
 */
public class ModeloParaLista extends AbstractTableModel{
    private String[] cabesalho = new String[]{"ID", "Nome", "Valor", "Status"};
    private  List<ProdutosDTO> lista = new ArrayList();
    @Override
    public int getRowCount() {
    return lista.size();
    }

    @Override
    public int getColumnCount() {
    return cabesalho.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
    var produto =lista.get(rowIndex);
    switch(columnIndex){
        case 0 ->{return  produto.getId();}
        case 1 ->{return produto.getNome();}
        case 2 ->{return produto.getValor();}
        case 3 ->{return produto.getStatus();}
    }
    return null;
    }

    @Override
    public String getColumnName(int column) {
        return cabesalho[column]; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    public void updateLista(List<ProdutosDTO> l){
    lista=l;
    fireTableDataChanged();
    }
}
