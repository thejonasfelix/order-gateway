package br.com.ordergateway.dao;

import br.com.ordergateway.model.OrdemGateway;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

public class OrdemGatewayDao {

    private final JdbcTemplate jdbcTemplate;

    public OrdemGatewayDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public void cadastrar(OrdemGateway ordem) {
        String sqlOrdem = "INSERT INTO tbl_ordem (codigo_ativo, quantidade, preco, tipo_ordem) VALUES (?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sqlOrdem, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, ordem.getCodigoAtivo());
            ps.setInt(2, ordem.getQuantidade());
            ps.setDouble(3, ordem.getPreco());
            ps.setString(4, ordem.getTipoOrdem());
            return ps;
        }, keyHolder);

        int idGerado = keyHolder.getKey().intValue();
        ordem.setId(idGerado);

        String sqlGateway = "INSERT INTO tbl_ordem_gateway (fk_ordem, porta_entrada, limite_slippage_maximo, status_roteamento) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sqlGateway, idGerado, ordem.getPortaEntrada(), ordem.getLimiteSlippageMaximo(), ordem.getStatusRoteamento());
    }

    public List<OrdemGateway> listarTodas() {
        String sql = """
            SELECT o.id_ordem AS id,
                   o.codigo_ativo AS codigoAtivo,
                   o.quantidade,
                   o.preco,
                   o.tipo_ordem AS tipoOrdem,
                   g.porta_entrada AS portaEntrada,
                   g.limite_slippage_maximo AS limiteSlippageMaximo,
                   g.status_roteamento AS statusRoteamento
            FROM tbl_ordem o
            INNER JOIN tbl_ordem_gateway g ON o.id_ordem = g.fk_ordem
        """;

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(OrdemGateway.class));
    }
    public List<OrdemGateway> buscarPorAtivo(String ativo) {
        String sql = """
            SELECT o.id_ordem AS id,
                   o.codigo_ativo AS codigoAtivo,
                   o.quantidade,
                   o.preco,
                   o.tipo_ordem AS tipoOrdem,
                   g.porta_entrada AS portaEntrada,
                   g.limite_slippage_maximo AS limiteSlippageMaximo,
                   g.status_roteamento AS statusRoteamento
            FROM tbl_ordem o
            INNER JOIN tbl_ordem_gateway g ON o.id_ordem = g.fk_ordem
            WHERE o.codigo_ativo = ?
        """;

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(OrdemGateway.class), ativo);
    }
    public List<OrdemGateway> buscarPorStatus(String status) {
        String sql = """
            SELECT o.id_ordem AS id,
                   o.codigo_ativo AS codigoAtivo,
                   o.quantidade,
                   o.preco,
                   o.tipo_ordem AS tipoOrdem,
                   g.porta_entrada AS portaEntrada,
                   g.limite_slippage_maximo AS limiteSlippageMaximo,
                   g.status_roteamento AS statusRoteamento
            FROM tbl_ordem o
            INNER JOIN tbl_ordem_gateway g ON o.id_ordem = g.fk_ordem
            WHERE g.status_roteamento = ?
        """;

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(OrdemGateway.class), status);
    }
}