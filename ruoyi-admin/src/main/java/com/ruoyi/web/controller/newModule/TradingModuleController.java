package com.ruoyi.web.controller.newModule;



import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.newModule.domain.ModuleCommodity;
import com.ruoyi.newModule.domain.ModuleOrder;
import com.ruoyi.newModule.service.IModuleCommodityService;
import com.ruoyi.newModule.service.IModuleOrderService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.nio.ByteBuffer;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
public class TradingModuleController extends BaseController {

    //订单表界面相关操作
    //全部查询
    @Autowired
    private IModuleOrderService iModuleOrderService;
    //分页查询
    @GetMapping("/selectModuleOrderList")
    public TableDataInfo selectModuleOrderList () {


        startPage();
        ModuleOrder moduleOrder = new ModuleOrder();
        List<ModuleOrder> moduleOrders = iModuleOrderService.selectModuleOrderList(moduleOrder);
        return getDataTable(moduleOrders);
    }

    //我的能源界面相关操作
    //查询
    @Autowired
    private IModuleCommodityService iModuleCommodityService;

    //查询我的列表
    @GetMapping("/selectModuleCommodityByUserName")
    public ModuleCommodity selectModuleCommodityByUserName () {
        String username = SecurityUtils.getUsername();
        return iModuleCommodityService.selectModuleCommodityByUserName(username);
    }

    //增加库存
    @PostMapping("/insertModuleCommodityOfStock")
    public void insertModuleCommodityOfStock (@RequestBody Map<String, Long> map) {
        String username = SecurityUtils.getUsername();
        ModuleCommodity one = iModuleCommodityService.selectModuleCommodityByUserName(username);
//        UUID uuid = UUID.randomUUID();
//        byte[] bytes = ByteBuffer.allocate(16).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array();
//        long id = ByteBuffer.wrap(bytes).getLong();
//        if (id < 0) {
//            id = -id;
//        }
        ModuleCommodity oneModuleCommodity = new ModuleCommodity();
        List<ModuleCommodity> moduleCommodities = iModuleCommodityService.selectModuleCommodityList(oneModuleCommodity);
        int size = moduleCommodities.size();
        if (one == null) {
            ModuleCommodity moduleCommodity = new ModuleCommodity();
            moduleCommodity.setId(size + 1L);
            moduleCommodity.setUserName(username);
            moduleCommodity.setUserAccountAddress("sadfjhkkadbw");
            moduleCommodity.setStock(map.get("stock"));
            iModuleCommodityService.insertModuleCommodity(moduleCommodity);
        } else {
            one.setStock(one.getStock() + map.get("stock"));
            iModuleCommodityService.updateModuleCommodity(one);
        }
    }

    public static class ShelfItem {
        private Long number;
        private Long price;

        public Long getNumber() {
            return number;
        }

        public void setNumber(Long number) {
            this.number = number;
        }

        public Long getPrice() {
            return price;
        }

        public void setPrice(Long price) {
            this.price = price;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getSellTime() {
            return sellTime;
        }

        public void setSellTime(String sellTime) {
            this.sellTime = sellTime;
        }

        private String address;
        private String sellTime;


        // getters and setters
    }

    //上架
    @PostMapping("/putOnShelves")
    public void putOnShelves(@RequestBody ShelfItem shelfItem) {
        String username = SecurityUtils.getUsername();
        ModuleCommodity one = iModuleCommodityService.selectModuleCommodityByUserName(username);
        one.setNumber(shelfItem.getNumber());
        one.setPrice(shelfItem.getPrice());
        one.setStock(one.getStock() - shelfItem.getNumber());
        one.setSellingRegions(shelfItem.getAddress());
        one.setSalesPeriod(shelfItem.getSellTime());
        iModuleCommodityService.updateModuleCommodity(one);
    }

    //下架
    @PostMapping("/outOnShelves")
    public void outOnShelves() {
        String username = SecurityUtils.getUsername();
        ModuleCommodity one = iModuleCommodityService.selectModuleCommodityByUserName(username);
        one.setStock(one.getStock() + one.getNumber());
        one.setNumber(0L);
        one.setPrice(0L);
        one.setSellingRegions("");
        one.setSalesPeriod("");
        iModuleCommodityService.updateModuleCommodity(one);
    }

    //在售能源界面相关操作
    //分页查询
    @GetMapping("/selectModuleCommodityList")
    public TableDataInfo selectModuleCommodityList () {
        startPage();
        ModuleCommodity moduleCommodity = new ModuleCommodity();
        List<ModuleCommodity> moduleCommoditys = iModuleCommodityService.selectModuleCommodityList(moduleCommodity);
        for (int i = 0; i < moduleCommoditys.size(); i++) {
            ModuleCommodity one = moduleCommoditys.get(i);
            if (one.getNumber() == null || one.getNumber() == 0) {
                moduleCommoditys.remove(i);
                i--;
            }
        }
        return getDataTable(moduleCommoditys);
    }

    //购买能源操作
    @Autowired
    private ISysUserService iSysUserService;

    @PostMapping("/buyModuleCommodity")
    public void buyModuleCommodity (@RequestBody Map<String, Long> map) {
        ModuleCommodity moduleCommodity = iModuleCommodityService.selectModuleCommodityById(map.get("id"));
        moduleCommodity.setNumber(moduleCommodity.getNumber() - map.get("number"));
        SysUser sell = iSysUserService.selectUserByUserName(moduleCommodity.getUserName());
        System.out.println(sell);
        iModuleCommodityService.updateModuleCommodity(moduleCommodity);

        ModuleOrder moduleOrder = new ModuleOrder();
        List<ModuleOrder> moduleOrders = iModuleOrderService.selectModuleOrderList(moduleOrder);
        if (moduleOrders.size() == 0) {
            ModuleOrder one = new ModuleOrder();
            SysUser sysUser = iSysUserService.selectUserByUserName(SecurityUtils.getUsername());
            one.setId(1L);
            one.setNumber("165416156156");
            one.setUserId(SecurityUtils.getUserId());
            one.setUserName(SecurityUtils.getUsername());
            one.setUserAccountAddress(sysUser.getAccountAddress());
            one.setSellerId(sell.getUserId());
            one.setSellerName(sell.getUserName());
            one.setSellerAccountAddress(sell.getAccountAddress());
            one.setBuyContent(map.get("number"));
            one.setAmount(moduleCommodity.getPrice() * map.get("number"));
            one.setBuyTime(new Date());
            iModuleOrderService.insertModuleOrder(one);
        } else {
            ModuleOrder order = new ModuleOrder();
            SysUser sysUser = iSysUserService.selectUserByUserName(SecurityUtils.getUsername());
            order.setId(moduleOrders.size() + 1L);
            order.setNumber("165416156156");
            order.setUserId(SecurityUtils.getUserId());
            order.setUserName(SecurityUtils.getUsername());
            order.setUserAccountAddress(sysUser.getAccountAddress());
            order.setSellerId(sell.getUserId());
            order.setSellerName(sell.getUserName());
            order.setSellerAccountAddress(sell.getAccountAddress());
            order.setBuyContent(map.get("number"));
            order.setAmount(moduleCommodity.getPrice() * map.get("number"));
            System.out.println(order.getSellerAccountAddress());
            order.setBuyTime(new Date());
            iModuleOrderService.insertModuleOrder(order);
        }
    }



}
