import catalog_admin.CategoryAdd;
import erase_shop.erase_shop_sa;
import product_adding.productTypes.simpleType;
import product_purchase.LogintestCustomer;
import product_purchase.purchase_customer_reg;
import product_purchase.setBillingAddress;
import sell_pro_auth.login_admin;
import sell_pro_auth.reg_admin;

public class full_flow_run {

	public static void main(String[] args) {
	//reg_admin.main(args);	
	login_admin.main(args);
	CategoryAdd.main(args);
	simpleType.main(args);
	LogintestCustomer.main(args);
	setBillingAddress.main(args);
	purchase_customer_reg.main(args);
	//erase_shop_sa.main(args);
	
	
	}

}
