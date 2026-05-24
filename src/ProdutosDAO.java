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
import java.util.List;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    public ProdutosDAO(){
     conn = new conectaDAO().connectDB();
    }
    public Respsotas cadastrarProduto (ProdutosDTO produto){
        
        try {
          var string ="insert into produtos(nome,valor,status)values(?,?,?)";
          var preparedeStatiment=conn.prepareStatement(string);
          preparedeStatiment.setString(1,produto.getNome());
          preparedeStatiment.setInt(2,produto.getValor());
          preparedeStatiment.setString(3, produto.getStatus());
          var respsota=preparedeStatiment.executeUpdate();
          if(respsota>0) return new Respsotas.Sucesso();
          else return new Respsotas.Falha("Ouve uma falha ao salvar o produto "+produto.getNome());
          
        } catch (Exception e) {
            e.printStackTrace();
            return new Respsotas.Falha("Ouve uma falha ao salvar o produto "+produto.getNome());
          
        } 
       
        
        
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
        preparedStatiment.close();
        return lista; 
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
        
    }
    
    public Respsotas update(Long id){
        try {
           var query = "update produtos set status=? where id =?";
           var preparedStatiment =conn.prepareStatement(query);
           preparedStatiment.setString(1,"Vendido");
           preparedStatiment.setLong(2, id);
           var update=preparedStatiment.executeUpdate();
           preparedStatiment.close();
           if(update==0)return new Respsotas.Falha("Erro ao vender produto");
           else return new Respsotas.Sucesso();
        } catch (Exception e) {
            e.printStackTrace();
            return new Respsotas.Falha("Falha ao vender produto");
        }
    
    }
    
    public List<ProdutosDTO> listarProdutosVendidos(){
        try {
            var query= "select * from produtos where status like 'Vendido'";
            var preparedStatiment =conn.prepareStatement(query);
            var lista =new ArrayList<ProdutosDTO>();
            var resultSet=preparedStatiment.executeQuery();
            while(resultSet.next()){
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
            preparedStatiment.close();
            return lista;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
     
    }
    
   public sealed interface Respsotas{
   record Sucesso()implements Respsotas{}
   record Falha(String mensagem)implements Respsotas{}
   }
}

