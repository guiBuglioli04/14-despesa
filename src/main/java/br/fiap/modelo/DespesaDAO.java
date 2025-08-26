package br.fiap.modelo;

import br.fiap.conexao.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DespesaDAO {
    private PreparedStatement ps;
    private ResultSet rs;
    private String sql;

    public void inserir(Despesa despesa){
        sql = "INSERT INTO java_despesa VALUES (seqd.nextval, ?, ?,?,?)";
        try (Connection connection = Conexao.conectar()) {
            ps = connection.prepareStatement(sql);

            // Use os métodos corretos de set para definir os valores
            //ps.setLong(1, despesa.getId());
            ps.setString(1, despesa.getDescricao());
            ps.setDouble(2, despesa.getValor());
            ps.setDate(3, Date.valueOf(despesa.getData()));
            ps.setLong(4,despesa.getCategoria().getId());

            // Executar o comando de inserção
            ps.execute();

        } catch (SQLException e) {
            System.out.println("Erro ao inserir despesa: " + e.getMessage());
        }
    }

    public List<Despesa> listar (){
        List<Despesa> lista = new ArrayList<>();
        sql ="Select * from java_despesa";

        try(Connection connection = Conexao.conectar()){
            ps = connection.prepareStatement(sql);
            rs= ps.executeQuery();
            while(rs.next()){
                Despesa despesa = new Despesa();
                despesa.setId(rs.getLong("id_despesa"));
                despesa.setDescricao(rs.getString("descricao"));
                despesa.setValor(rs.getDouble("valor"));
                despesa.setCategoria(new Categoria(rs.getLong("id_categoria"),""));
                despesa.setData(rs.getDate("data").toLocalDate());
                lista.add(despesa);
            }
        }catch(SQLException e){
            System.out.println("Erro ao listar despesas\n"+ e.getMessage());
        }
        return lista;
    }

    public List<Despesa> relatorio(){
        List<Despesa> lista = new ArrayList<>();
        sql ="SELECT d.descricao, d.valor, d.data, c.categoria\n" +
                "FROM java_despesa d\n" +
                "INNER JOIN java_categoria c \n" +
                "ON d.id_categoria = c.id_categoria";

        try(Connection connection = Conexao.conectar()){
            ps = connection.prepareStatement(sql);
            rs= ps.executeQuery();
            while(rs.next()){
                Despesa despesa = new Despesa();
                despesa.setDescricao(rs.getString("descricao"));
                despesa.setValor(rs.getDouble("valor"));
                despesa.setData(rs.getDate("Data").toLocalDate());
                despesa.setCategoria(new Categoria(0l,rs.getString("categoria")));
                lista.add(despesa);
            }
        }catch(SQLException e){
            System.out.println("Erro ao listar despesas\n"+ e.getMessage());
        }
        return lista;
    }

}
