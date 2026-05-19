/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    public ProdutosDAO(){
     conn = new conectaDAO().connectDB();
    }
    public void cadastrarProduto (ProdutosDTO produto){
        
        
       
        
        
    }
    
    public ArrayList<ProdutosDTO> listarProdutos(){
        try {
           var querye ="select * from produtos";
        var preparedStatiment =conn.prepareStatement(querye);
        var lista=new ArrayList<ProdutosDTO>();
        var resultSet =preparedStatiment.executeQuery();
            while (resultSet.next()) {                
                var produto =new ProdutosDTO();
                var id =resultSet.getInt("id");
                var nome =resultSet.getString("nome");
                var valor=resultSet.getInt("valor");
                var estatus=resultSet.getString("status");
                produto.setId(id);
                produto.setNome(nome);
                produto.setStatus(estatus);
                produto.setValor(valor);
                lista.add(produto);
            }
        return lista; 
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
        
    }
    
    
    
        
}

