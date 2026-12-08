package com.codeway.daoTemplate.sample;

import com.codeway.daoTemplate.dao.GenericDaoImpl;
//import com.codeway.daoTemplate.utils.TemplateLogger;
//import com.codeway.daoTemplate.utils.PooledDataSource;

public class UserDaoImpl extends GenericDaoImpl<Integer, User> {

	public UserDaoImpl() {
		super(User.class, new MyDataSource());

//		super(User.class, PooledDataSource.getInstance());
//		TemplateLogger.shouldLog =false;
	}

	public User getUserByMobileNo(String mobile) throws Exception {
		 return getSingleEntity("mobile=?", mobile);
	}

//	public List<User> searchUsersByName(String name) throws Exception {
//		return getList("name like ?", "%"+name+"%");
//	}
//	private static UserDaoImpl instance;
//
//	public static UserDaoImpl getInstance() {
//		if(instance ==null){
//			synchronized (UserDaoImpl.class) {
//	            if(instance == null){
//	                instance = new UserDaoImpl();
//	            }
//	        }
//		}
//		return instance;
//	}

	public static void main(String[] args) throws Exception{

		UserDaoImpl userDao = new UserDaoImpl();

		// 1. CREATE : menyimpan data user baru
		User user = new User();
		user.setEmail("test@abc1.com");
		user.setName("user 2 ");
		user.setMobile("081234567890");

		userDao.save(user);
		System.out.println("== CREATE == data tersimpan dengan id : " + user.getId());

		// 2. READ : mengambil data user berdasarkan nomor HP
		User existing = userDao.getUserByMobileNo("081234567890");

		System.out.println("== READ == nama : " + existing.getName()
				+ ", email : " + existing.getEmail());

		// 3. UPDATE : mengubah data user, lalu menyimpan perubahannya
		existing.setName("user 2 (sudah diupdate)");
		existing.setEmail("update@abc1.com");
		userDao.update(existing);

		User setelahUpdate = userDao.get(existing.getId());
		System.out.println("== UPDATE == nama : " + setelahUpdate.getName()
				+ ", email : " + setelahUpdate.getEmail());

		// 4. DELETE : menghapus data user berdasarkan id
		userDao.remove(existing.getId());

		User setelahDelete = userDao.get(existing.getId());
		if (setelahDelete == null) {
			System.out.println("== DELETE == data dengan id " + existing.getId() + " berhasil dihapus");
		} else {
			System.out.println("== DELETE == data dengan id " + existing.getId() + " masih ada");
		}

	}
}
