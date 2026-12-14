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
        String sql = "insert into cerveja "
                + "(idUsuario, nome, tipo, teorAlcoolico, ibu, pais, fabricante, data, local, avaliacao, comentarios) "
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
        String sql = "select * from cerveja";

        try {
            LinkedList<Cerveja> cervejas = new LinkedList<Cerveja>();

            PreparedStatement stmt = this.conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Cerveja c = new Cerveja(
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        rs.getDouble("teorAlcoolico"),
                        rs.getInt("ibu"),
                        rs.getString("pais"),
                        rs.getString("fabricante"),
                        rs.getDate("data"),
                        rs.getString("local"),
                        rs.getDouble("avaliacao"),
                        rs.getString("comentarios")
                );

                c.setId(rs.getInt("id"));
                c.setIdUsuario(rs.getInt("idUsuario"));

                cervejas.add(c);
            }

            rs.close();
            stmt.close();

            return cervejas;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<Object[]> buscarMediaPorTipo(int idUsuario) {

        String sql = "select tipo, count(*) as quantidade, "
                + "round(avg(avaliacao), 2) as media "
                + "from cerveja where idUsuario = ? "
                + "group by tipo order by media desc";

        LinkedList<Object[]> resultado = new LinkedList<>();

        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, idUsuario);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                resultado.add(new Object[]{
                    rs.getString("tipo"),
                    rs.getInt("quantidade"),
                    rs.getDouble("media")
                });
            }

            rs.close();
            stmt.close();

            return resultado;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<Object[]> buscarRankingFavoritas(int idUsuario) {

        String sql = "select nome, fabricante, tipo, "
                + "round(avg(avaliacao), 2) as media, count(*) as degustacoes "
                + "from cerveja where idUsuario = ? "
                + "group by nome, fabricante, tipo "
                + "order by media desc, degustacoes desc, nome asc";

        LinkedList<Object[]> resultado = new LinkedList<>();

        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, idUsuario);

            ResultSet rs = stmt.executeQuery();

            int posicao = 1;

            while (rs.next()) {
                resultado.add(new Object[]{
                    posicao++,
                    rs.getString("nome"),
                    rs.getString("fabricante"),
                    rs.getString("tipo"),
                    rs.getDouble("media"),
                    rs.getInt("degustacoes")
                });
            }

            rs.close();
            stmt.close();

            return resultado;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<Object[]> buscarDegustacoesPorMes(int idUsuario, int mes, int ano) {

        String sql = "SELECT MONTH(data) AS numero_mes, "
                + "YEAR(data) AS ano, COUNT(*) AS quantidade "
                + "FROM cerveja WHERE idUsuario = ? ";

        if (mes != 0) {
            sql += "AND MONTH(data) = ? ";
        }

        if (ano != 0) {
            sql += "AND YEAR(data) = ? ";
        }

        sql += "GROUP BY YEAR(data), MONTH(data) "
                + "ORDER BY ano DESC, numero_mes DESC";

        LinkedList<Object[]> resultado = new LinkedList<>();

        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);

            int parametro = 1;
            stmt.setInt(parametro++, idUsuario);

            if (mes != 0) {
                stmt.setInt(parametro++, mes);
            }

            if (ano != 0) {
                stmt.setInt(parametro++, ano);
            }

            ResultSet rs = stmt.executeQuery();

            String[] meses = {
                "Janeiro", "Fevereiro", "Março", "Abril",
                "Maio", "Junho", "Julho", "Agosto",
                "Setembro", "Outubro", "Novembro", "Dezembro"
            };

            while (rs.next()) {
                resultado.add(new Object[]{
                    meses[rs.getInt("numero_mes") - 1],
                    rs.getInt("ano"),
                    rs.getInt("quantidade")
                });
            }

            rs.close();
            stmt.close();

            return resultado;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<Cerveja> listarMinhasCervejas(int idUsuario) {

        String sql = "SELECT * FROM cerveja "
                + "WHERE idUsuario = ? "
                + "ORDER BY data DESC";

        LinkedList<Cerveja> cervejas = new LinkedList<>();

        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, idUsuario);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Cerveja c = new Cerveja(
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        rs.getDouble("teorAlcoolico"),
                        rs.getInt("ibu"),
                        rs.getString("pais"),
                        rs.getString("fabricante"),
                        rs.getDate("data"),
                        rs.getString("local"),
                        rs.getDouble("avaliacao"),
                        rs.getString("comentarios")
                );

                c.setId(rs.getInt("id"));
                c.setIdUsuario(rs.getInt("idUsuario"));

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
        String sql = "select * from cerveja where nome like ?";

        try {
            LinkedList<Cerveja> cervejas = new LinkedList<Cerveja>();

            PreparedStatement stmt = this.conexao.prepareStatement(sql);
            stmt.setString(1, "%" + nome + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Cerveja c = new Cerveja(
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        rs.getDouble("teorAlcoolico"),
                        rs.getInt("ibu"),
                        rs.getString("pais"),
                        rs.getString("fabricante"),
                        rs.getDate("data"),
                        rs.getString("local"),
                        rs.getDouble("avaliacao"),
                        rs.getString("comentarios")
                );

                c.setId(rs.getInt("id"));
                c.setIdUsuario(rs.getInt("idUsuario"));

                cervejas.add(c);
            }

            rs.close();
            stmt.close();

            return cervejas;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Cerveja buscarPorNomeUsuario(int idUsuario, String nome) {

        String sql = "SELECT * FROM cerveja "
                + "WHERE idUsuario = ? "
                + "AND LOWER(nome) = LOWER(?) "
                + "ORDER BY data DESC LIMIT 1";

        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);

            stmt.setInt(1, idUsuario);
            stmt.setString(2, nome);

            ResultSet rs = stmt.executeQuery();

            Cerveja cerveja = null;

            if (rs.next()) {

                cerveja = new Cerveja(
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        rs.getDouble("teorAlcoolico"),
                        rs.getInt("ibu"),
                        rs.getString("pais"),
                        rs.getString("fabricante"),
                        rs.getDate("data"),
                        rs.getString("local"),
                        rs.getDouble("avaliacao"),
                        rs.getString("comentarios")
                );

                cerveja.setId(rs.getInt("id"));
                cerveja.setIdUsuario(rs.getInt("idUsuario"));
            }

            rs.close();
            stmt.close();

            return cerveja;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public LinkedList<Cerveja> buscarHistorico(Cerveja cerveja) {

        LinkedList<Cerveja> historico = new LinkedList<>();

        String sql = "SELECT * FROM cerveja "
                + "WHERE idUsuario = ? "
                + "AND LOWER(nome) = LOWER(?) "
                + "AND fabricante <=> ? "
                + "ORDER BY data DESC, id DESC";

        try {

            PreparedStatement stmt = conexao.prepareStatement(sql);

            stmt.setInt(1, cerveja.getIdUsuario());
            stmt.setString(2, cerveja.getNome());
            stmt.setString(3, cerveja.getFabricante());

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Cerveja c = new Cerveja(
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        rs.getDouble("teorAlcoolico"),
                        rs.getInt("ibu"),
                        rs.getString("pais"),
                        rs.getString("fabricante"),
                        rs.getDate("data"),
                        rs.getString("local"),
                        rs.getDouble("avaliacao"),
                        rs.getString("comentarios")
                );

                c.setId(rs.getInt("id"));
                c.setIdUsuario(rs.getInt("idUsuario"));

                historico.add(c);
            }

            rs.close();
            stmt.close();

            return historico;

        } catch (SQLException e) {

            throw new RuntimeException(e);
        }
    }

    public Cerveja procurar(int id) {
        String sql = "select * from cerveja where id = ?";

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Cerveja c = new Cerveja(
                        rs.getString("nome"),
                        rs.getString("tipo"),
                        rs.getDouble("teorAlcoolico"),
                        rs.getInt("ibu"),
                        rs.getString("pais"),
                        rs.getString("fabricante"),
                        rs.getDate("data"),
                        rs.getString("local"),
                        rs.getDouble("avaliacao"),
                        rs.getString("comentarios")
                );

                c.setId(rs.getInt("id"));
                c.setIdUsuario(rs.getInt("idUsuario"));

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
        String sql = "update cerveja set "
                + "nome=?, tipo=?, teorAlcoolico=?, ibu=?, "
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
        String sql = "delete from cerveja where id = ?";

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
