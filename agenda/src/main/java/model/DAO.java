package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// TODO: Auto-generated Javadoc
/**
 * The Class DAO.
 */
public class DAO {
	
	/** The drive. */
	private String drive = "com.mysql.cj.jdbc.Driver";
	
	/** The url. */
	private String url = "jdbc:mysql://127.0.0.1:3306/dbagenda?useTimezone=true&serverTimezone=UTC";
	
	/** The user. */
	private String user = "root";
	
	/** The password. */
	private String password = "123456";
		
	/**
	 * Conectar.
	 *
	 * @return the connection
	 */
	private Connection conectar() {
		Connection con = null;
		try {
			Class.forName(drive);
			con = DriverManager.getConnection(url, user, password);
			return con;
		} catch (Exception e) {
		 e.printStackTrace();
		 return null;
		}
	}
	
	/**
	 * Inserir contatos.
	 *
	 * @param contato the contato
	 */
	public void inserirContatos(JavaBeans contato) {
		String sql = "insert into contatos (nome, fone, email) values (?,?,?)";
		Connection con = conectar();
		try {
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, contato.getNome());
			st.setString(2, contato.getFone());
			st.setString(3, contato.getEmail());
			st.executeUpdate();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Contatos.
	 *
	 * @return the array list
	 */
	public ArrayList<JavaBeans> contatos(){
		String sql = "select * from contatos order by nome";
		ArrayList<JavaBeans> lista = new ArrayList<>();
		Connection con = conectar();
		try {
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet rs = st.executeQuery();
			while(rs.next()) {
				String idcon = rs.getString("idcon");
				String nome = rs.getString("nome");
				String fone = rs.getString("fone");
				String email = rs.getString("email");
				lista.add(new JavaBeans(idcon, nome, fone, email));
			}
			con.close();
			return lista;
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	/**
	 * Selecionar contato.
	 *
	 * @param contato the contato
	 */
	public void selecionarContato(JavaBeans contato) {
		String sql = "select * from contatos where idcon = ?";
		Connection con = conectar();
		try {
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, contato.getIdcon());
			ResultSet rs = st.executeQuery();
			while(rs.next()) {
				contato.setIdcon(rs.getString(1));
				contato.setNome(rs.getString(2));
				contato.setFone(rs.getString(3));
				contato.setEmail(rs.getString(4));
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Alterar contato.
	 *
	 * @param contato the contato
	 */
	public void alterarContato(JavaBeans contato) {
		String sql = "update contatos set nome=?, fone=?, email=? where idcon=?";
		Connection con = conectar();
		try {
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1,	contato.getNome());
			st.setString(2, contato.getFone());
			st.setString(3, contato.getEmail());
			st.setString(4, contato.getIdcon());
			st.executeUpdate();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Deletar contato.
	 *
	 * @param contato the contato
	 */
	public void deletarContato(JavaBeans contato) {
		String sql = "delete from contatos where idcon = ?";
		Connection con = conectar();
		try {
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, contato.getIdcon());
			st.executeUpdate();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

}
