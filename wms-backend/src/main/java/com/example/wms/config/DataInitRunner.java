package com.example.wms.config;

import com.example.wms.entity.SysUser;
import com.example.wms.entity.WarehouseType;
import com.example.wms.entity.Warehouse;
import com.example.wms.entity.Location;
import com.example.wms.entity.ProductParam;
import com.example.wms.service.SysUserService;
import com.example.wms.service.WarehouseTypeService;
import com.example.wms.service.WarehouseService;
import com.example.wms.service.LocationService;
import com.example.wms.service.ProductParamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitRunner implements CommandLineRunner {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private WarehouseTypeService warehouseTypeService;

    @Autowired
    private WarehouseService warehouseService;

    @Autowired
    private LocationService locationService;

    @Autowired
    private ProductParamService productParamService;

    @Override
    public void run(String... args) throws Exception {
        if (sysUserService.count() == 0) {
            SysUser admin = new SysUser();
            admin.setUsername("admin");
            admin.setPassword("123456");
            admin.setRealName("管理员");
            admin.setRoleType("仓库管理员");
            admin.setPhone("");
            admin.setStatus("正常");
            sysUserService.save(admin);
        }

        if (warehouseTypeService.count() == 0) {
            WarehouseType type1 = new WarehouseType();
            type1.setTypeName("原材料仓");
            type1.setRemark("存放原材料");
            warehouseTypeService.save(type1);

            WarehouseType type2 = new WarehouseType();
            type2.setTypeName("成品仓");
            type2.setRemark("存放成品");
            warehouseTypeService.save(type2);

            WarehouseType type3 = new WarehouseType();
            type3.setTypeName("半成品仓");
            type3.setRemark("存放半成品");
            warehouseTypeService.save(type3);
        }

        if (warehouseService.count() == 0) {
            Warehouse wh1 = new Warehouse();
            wh1.setWarehouseName("一号仓库");
            wh1.setTypeId(1);
            wh1.setMaxCapacity(10000.0);
            warehouseService.save(wh1);

            Warehouse wh2 = new Warehouse();
            wh2.setWarehouseName("二号仓库");
            wh2.setTypeId(2);
            wh2.setMaxCapacity(5000.0);
            warehouseService.save(wh2);
        }

        if (locationService.count() == 0) {
            Location loc1 = new Location();
            loc1.setWarehouseId(1);
            loc1.setLocName("A区-001");
            loc1.setSingleMaxNum(1000.0);
            loc1.setAreaType("常规区");
            locationService.save(loc1);

            Location loc2 = new Location();
            loc2.setWarehouseId(1);
            loc2.setLocName("A区-002");
            loc2.setSingleMaxNum(1000.0);
            loc2.setAreaType("常规区");
            locationService.save(loc2);

            Location loc3 = new Location();
            loc3.setWarehouseId(2);
            loc3.setLocName("B区-001");
            loc3.setSingleMaxNum(500.0);
            loc3.setAreaType("常规区");
            locationService.save(loc3);
        }

        if (productParamService.count() == 0) {
            ProductParam pp1 = new ProductParam();
            pp1.setProductCode("P001");
            pp1.setMinStock(100.0);
            pp1.setMaxStock(1000.0);
            pp1.setStoreDeadline(30);
            productParamService.save(pp1);

            ProductParam pp2 = new ProductParam();
            pp2.setProductCode("P002");
            pp2.setMinStock(50.0);
            pp2.setMaxStock(500.0);
            pp2.setStoreDeadline(60);
            productParamService.save(pp2);
        }
    }
}