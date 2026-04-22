package gl2.example.ho;

import gl2.example.shared.JdbcInsert;
import gl2.example.shared.SaleRepository;

import java.util.List;

public class HOService {

    public List<String> getAllSales() throws Exception {
        return SaleRepository.getAllHO();
    }
    public static void saveSale(String msg) throws Exception {
        JdbcInsert.insertHO(msg);

    }


}