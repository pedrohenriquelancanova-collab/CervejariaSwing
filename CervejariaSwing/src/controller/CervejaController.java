
package controller;

import cervejaria.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import model.Cerveja;

public class CervejaController {

    private Connection conexao;

    public CervejaController() {
        this.conexao = Conexao.getConexao();
    }

    public void adicionar(Cerveja c) {
        String sql = "insert into cad_cerveja "
                + "(id_usuario, nome, tipo, teor_alcoolico, ibu, pais, fabricante, data, local, avaliacao, comentarios) "
                + "values (?,?,?,?,?,?,?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setInt(1, c.getIdUsuario());
            stmt.setString(2, c.getNome());
            stmt.setString(3, c.getTipo());
            stmt.setDouble(4, c.getTeorAlcoolico());
            stmt.setInt(5, c.getIbu());
            stmt.setString(6, c.getPais());
            stmt.setString(7, c.getFabricante());
            stmt.setDate(8, c.getData());
            stmt.setString(9, c.getLocal());
            stmt.setDouble(10, c.getAvaliacao());
            stmt.setString(11, c.getComentarios());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<Cerveja> listar() {
        String sql = "select * from cad_cerveja";

        try {
            LinkedList<Cerveja> cervejas = new LinkedList<Cerveja>();

            PreparedStatement stmt = this.conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Cerveja c = new Cerveja(
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        rs.getDouble("teor_alcoolico"),
                        rs.getInt("ibu"),
                        rs.getString("pais"),
                        rs.getString("fabricante"),
                        rs.getDate("data"),
                        rs.getString("local"),
                        rs.getDouble("avaliacao"),
                        rs.getString("comentarios")
                );

                c.setId(rs.getInt("id"));
                c.setIdUsuario(rs.getInt("id_usuario"));

                cervejas.add(c);
            }

            rs.close();
            stmt.close();

            return cervejas;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<Cerveja> procurar(String nome) {
        String sql = "select * from cad_cerveja where nome like ?";

        try {
            LinkedList<Cerveja> cervejas = new LinkedList<Cerveja>();

            PreparedStatement stmt = this.conexao.prepareStatement(sql);
            stmt.setString(1, "%" + nome + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Cerveja c = new Cerveja(
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        rs.getDouble("teor_alcoolico"),
                        rs.getInt("ibu"),
                        rs.getString("pais"),
                        rs.getString("fabricante"),
                        rs.getDate("data"),
                        rs.getString("local"),
                        rs.getDouble("avaliacao"),
                        rs.getString("comentarios")
                );

                c.setId(rs.getInt("id"));
                c.setIdUsuario(rs.getInt("id_usuario"));

                cervejas.add(c);
            }

            rs.close();
            stmt.close();

            return cervejas;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Cerveja procurar(int id) {
        String sql = "select * from cad_cerveja where id = ?";

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Cerveja c = new Cerveja(
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        rs.getDouble("teor_alcoolico"),
                        rs.getInt("ibu"),
                        rs.getString("pais"),
                        rs.getString("fabricante"),
                        rs.getDate("data"),
                        rs.getString("local"),
                        rs.getDouble("avaliacao"),
                        rs.getString("comentarios")
                );

                c.setId(rs.getInt("id"));
                c.setIdUsuario(rs.getInt("id_usuario"));

                rs.close();
                stmt.close();

                return c;
            }

            rs.close();
            stmt.close();

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void alterar(Cerveja c) {
        String sql = "update cad_cerveja set "
                + "nome=?, tipo=?, teor_alcoolico=?, ibu=?, "
                + "pais=?, fabricante=?, data=?, "
                + "local=?, avaliacao=?, comentarios=? where id=?";

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getTipo());
            stmt.setDouble(3, c.getTeorAlcoolico());
            stmt.setInt(4, c.getIbu());
            stmt.setString(5, c.getPais());
            stmt.setString(6, c.getFabricante());
            stmt.setDate(7, c.getData());
            stmt.setString(8, c.getLocal());
            stmt.setDouble(9, c.getAvaliacao());
            stmt.setString(10, c.getComentarios());
            stmt.setInt(11, c.getId());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void remover(Cerveja c) {
        String sql = "delete from cad_cerveja where id = ?";

        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);

            stmt.setInt(1, c.getId());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}