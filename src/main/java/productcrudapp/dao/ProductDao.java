package productcrudapp.dao;


import javax.transaction.Transactional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import productcrudapp.model.Product;
import java.util.List;

@Repository
@Transactional
public class ProductDao {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }
//Create
    public void save(Product product) {
        getSession().saveOrUpdate(product);
    }


    //Get all product
    public List<Product> getProducts() {
        return getSession()
                .createQuery("from Product", Product.class)
                .list();
    }

    //get single product
    public Product getProduct(int id) {
        return getSession().get(Product.class, id);
    }

//    delete the single product
    public void deleteProduct(int id) {
        Product p = getSession().get(Product.class, id);
        if (p != null) {
            getSession().delete(p);
        }
    }
}

