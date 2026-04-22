package gl2.example.bo;


import gl2.example.shared.*;

import java.util.List;

public class BOService {

    private final RabbitMQService mq = new RabbitMQService();

    public BOService() throws Exception {
    }

    public void addSale(String boId, Sale sale) throws Exception {
        SaleRepository.insertBO(boId, sale);
    }

    public List<String> getUnsynced(String boId) throws Exception {
        return SaleRepository.getUnsyncedBO(boId);
    }

    public void sync(String boId) throws Exception {
        List<String> data = SaleRepository.getUnsyncedBO(boId);
        System.out.println(data);


        // send BO identity + data
        mq.send(data);

        SaleRepository.markSyncedBO(boId);
    }
}