package com.badminton.common.core.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 城市代码工具类
 * 处理城市编号到省市区三级行政单位的转换
 * 
 * 使用示例：
 * 1. 直辖市：500102 重庆市涪陵区 → province=重庆市，city=重庆市，district=涪陵区
 * 2. 普通城市：510107 四川省成都市武侯区 → province=四川省，city=成都市，district=武侯区
 */
@Slf4j
@Component
public class CityCodeUtil {
    
    /**
     * 城市代码映射表（硬编码全国省市区数据）
     * 格式：城市代码 -> RegionInfo(省，市，区)
     */
    private static final Map<String, RegionInfo> CITY_CODE_MAP = new HashMap<>();
    
    static {
        // ========== 直辖市 ==========
        // 北京市
        CITY_CODE_MAP.put("110101", new RegionInfo("北京市", "北京市", "东城区"));
        CITY_CODE_MAP.put("110102", new RegionInfo("北京市", "北京市", "西城区"));
        CITY_CODE_MAP.put("110105", new RegionInfo("北京市", "北京市", "朝阳区"));
        CITY_CODE_MAP.put("110106", new RegionInfo("北京市", "北京市", "丰台区"));
        CITY_CODE_MAP.put("110107", new RegionInfo("北京市", "北京市", "石景山区"));
        CITY_CODE_MAP.put("110108", new RegionInfo("北京市", "北京市", "海淀区"));
        CITY_CODE_MAP.put("110109", new RegionInfo("北京市", "北京市", "门头沟区"));
        CITY_CODE_MAP.put("110111", new RegionInfo("北京市", "北京市", "房山区"));
        CITY_CODE_MAP.put("110112", new RegionInfo("北京市", "北京市", "通州区"));
        CITY_CODE_MAP.put("110113", new RegionInfo("北京市", "北京市", "顺义区"));
        CITY_CODE_MAP.put("110114", new RegionInfo("北京市", "北京市", "昌平区"));
        CITY_CODE_MAP.put("110115", new RegionInfo("北京市", "北京市", "大兴区"));
        CITY_CODE_MAP.put("110116", new RegionInfo("北京市", "北京市", "怀柔区"));
        CITY_CODE_MAP.put("110117", new RegionInfo("北京市", "北京市", "平谷区"));
        CITY_CODE_MAP.put("110118", new RegionInfo("北京市", "北京市", "密云区"));
        CITY_CODE_MAP.put("110119", new RegionInfo("北京市", "北京市", "延庆区"));
        
        // 天津市
        CITY_CODE_MAP.put("120101", new RegionInfo("天津市", "天津市", "和平区"));
        CITY_CODE_MAP.put("120102", new RegionInfo("天津市", "天津市", "河东区"));
        CITY_CODE_MAP.put("120103", new RegionInfo("天津市", "天津市", "河西区"));
        CITY_CODE_MAP.put("120104", new RegionInfo("天津市", "天津市", "南开区"));
        CITY_CODE_MAP.put("120105", new RegionInfo("天津市", "天津市", "河北区"));
        CITY_CODE_MAP.put("120106", new RegionInfo("天津市", "天津市", "红桥区"));
        CITY_CODE_MAP.put("120110", new RegionInfo("天津市", "天津市", "东丽区"));
        CITY_CODE_MAP.put("120111", new RegionInfo("天津市", "天津市", "西青区"));
        CITY_CODE_MAP.put("120112", new RegionInfo("天津市", "天津市", "津南区"));
        CITY_CODE_MAP.put("120113", new RegionInfo("天津市", "天津市", "北辰区"));
        CITY_CODE_MAP.put("120114", new RegionInfo("天津市", "天津市", "武清区"));
        CITY_CODE_MAP.put("120115", new RegionInfo("天津市", "天津市", "宝坻区"));
        CITY_CODE_MAP.put("120116", new RegionInfo("天津市", "天津市", "滨海新区"));
        CITY_CODE_MAP.put("120117", new RegionInfo("天津市", "天津市", "宁河区"));
        CITY_CODE_MAP.put("120118", new RegionInfo("天津市", "天津市", "静海区"));
        CITY_CODE_MAP.put("120119", new RegionInfo("天津市", "天津市", "蓟州区"));
        
        // 上海市
        CITY_CODE_MAP.put("310101", new RegionInfo("上海市", "上海市", "黄浦区"));
        CITY_CODE_MAP.put("310104", new RegionInfo("上海市", "上海市", "徐汇区"));
        CITY_CODE_MAP.put("310105", new RegionInfo("上海市", "上海市", "长宁区"));
        CITY_CODE_MAP.put("310106", new RegionInfo("上海市", "上海市", "静安区"));
        CITY_CODE_MAP.put("310107", new RegionInfo("上海市", "上海市", "普陀区"));
        CITY_CODE_MAP.put("310109", new RegionInfo("上海市", "上海市", "虹口区"));
        CITY_CODE_MAP.put("310110", new RegionInfo("上海市", "上海市", "杨浦区"));
        CITY_CODE_MAP.put("310112", new RegionInfo("上海市", "上海市", "闵行区"));
        CITY_CODE_MAP.put("310113", new RegionInfo("上海市", "上海市", "宝山区"));
        CITY_CODE_MAP.put("310114", new RegionInfo("上海市", "上海市", "嘉定区"));
        CITY_CODE_MAP.put("310115", new RegionInfo("上海市", "上海市", "浦东新区"));
        CITY_CODE_MAP.put("310116", new RegionInfo("上海市", "上海市", "金山区"));
        CITY_CODE_MAP.put("310117", new RegionInfo("上海市", "上海市", "松江区"));
        CITY_CODE_MAP.put("310118", new RegionInfo("上海市", "上海市", "青浦区"));
        CITY_CODE_MAP.put("310120", new RegionInfo("上海市", "上海市", "奉贤区"));
        CITY_CODE_MAP.put("310151", new RegionInfo("上海市", "上海市", "崇明区"));
        
        // 重庆市
        CITY_CODE_MAP.put("500101", new RegionInfo("重庆市", "重庆市", "万州区"));
        CITY_CODE_MAP.put("500102", new RegionInfo("重庆市", "重庆市", "涪陵区"));
        CITY_CODE_MAP.put("500103", new RegionInfo("重庆市", "重庆市", "渝中区"));
        CITY_CODE_MAP.put("500104", new RegionInfo("重庆市", "重庆市", "江北区"));
        CITY_CODE_MAP.put("500105", new RegionInfo("重庆市", "重庆市", "沙坪坝区"));
        CITY_CODE_MAP.put("500106", new RegionInfo("重庆市", "重庆市", "九龙坡区"));
        CITY_CODE_MAP.put("500107", new RegionInfo("重庆市", "重庆市", "南岸区"));
        CITY_CODE_MAP.put("500108", new RegionInfo("重庆市", "重庆市", "北碚区"));
        CITY_CODE_MAP.put("500109", new RegionInfo("重庆市", "重庆市", "綦江区"));
        CITY_CODE_MAP.put("500110", new RegionInfo("重庆市", "重庆市", "大足区"));
        CITY_CODE_MAP.put("500111", new RegionInfo("重庆市", "重庆市", "渝北区"));
        CITY_CODE_MAP.put("500112", new RegionInfo("重庆市", "重庆市", "巴南区"));
        CITY_CODE_MAP.put("500113", new RegionInfo("重庆市", "重庆市", "黔江区"));
        CITY_CODE_MAP.put("500114", new RegionInfo("重庆市", "重庆市", "长寿区"));
        CITY_CODE_MAP.put("500115", new RegionInfo("重庆市", "重庆市", "江津区"));
        CITY_CODE_MAP.put("500116", new RegionInfo("重庆市", "重庆市", "合川区"));
        CITY_CODE_MAP.put("500117", new RegionInfo("重庆市", "重庆市", "永川区"));
        CITY_CODE_MAP.put("500118", new RegionInfo("重庆市", "重庆市", "南川区"));
        CITY_CODE_MAP.put("500119", new RegionInfo("重庆市", "重庆市", "璧山区"));
        CITY_CODE_MAP.put("500120", new RegionInfo("重庆市", "重庆市", "铜梁区"));
        CITY_CODE_MAP.put("500151", new RegionInfo("重庆市", "重庆市", "潼南区"));
        CITY_CODE_MAP.put("500152", new RegionInfo("重庆市", "重庆市", "荣昌区"));
        CITY_CODE_MAP.put("500153", new RegionInfo("重庆市", "重庆市", "开州区"));
        CITY_CODE_MAP.put("500154", new RegionInfo("重庆市", "重庆市", "梁平区"));
        CITY_CODE_MAP.put("500155", new RegionInfo("重庆市", "重庆市", "武隆区"));
        
        // ========== 四川省 ==========
        CITY_CODE_MAP.put("510104", new RegionInfo("四川省", "成都市", "锦江区"));
        CITY_CODE_MAP.put("510105", new RegionInfo("四川省", "成都市", "青羊区"));
        CITY_CODE_MAP.put("510106", new RegionInfo("四川省", "成都市", "金牛区"));
        CITY_CODE_MAP.put("510107", new RegionInfo("四川省", "成都市", "武侯区"));
        CITY_CODE_MAP.put("510108", new RegionInfo("四川省", "成都市", "成华区"));
        CITY_CODE_MAP.put("510112", new RegionInfo("四川省", "成都市", "龙泉驿区"));
        CITY_CODE_MAP.put("510113", new RegionInfo("四川省", "成都市", "青白江区"));
        CITY_CODE_MAP.put("510114", new RegionInfo("四川省", "成都市", "新都区"));
        CITY_CODE_MAP.put("510115", new RegionInfo("四川省", "成都市", "温江区"));
        CITY_CODE_MAP.put("510116", new RegionInfo("四川省", "成都市", "双流区"));
        CITY_CODE_MAP.put("510117", new RegionInfo("四川省", "成都市", "郫都区"));
        CITY_CODE_MAP.put("510151", new RegionInfo("四川省", "成都市", "简阳市"));
        CITY_CODE_MAP.put("510152", new RegionInfo("四川省", "成都市", "都江堰市"));
        CITY_CODE_MAP.put("510153", new RegionInfo("四川省", "成都市", "彭州市"));
        CITY_CODE_MAP.put("510154", new RegionInfo("四川省", "成都市", "邛崃市"));
        CITY_CODE_MAP.put("510181", new RegionInfo("四川省", "成都市", "崇州市"));
        CITY_CODE_MAP.put("510182", new RegionInfo("四川省", "成都市", "金堂县"));
        CITY_CODE_MAP.put("510183", new RegionInfo("四川省", "成都市", "大邑县"));
        CITY_CODE_MAP.put("510184", new RegionInfo("四川省", "成都市", "蒲江县"));
        CITY_CODE_MAP.put("510185", new RegionInfo("四川省", "成都市", "新津县"));
        
        // 绵阳市
        CITY_CODE_MAP.put("510703", new RegionInfo("四川省", "绵阳市", "涪城区"));
        CITY_CODE_MAP.put("510704", new RegionInfo("四川省", "绵阳市", "游仙区"));
        CITY_CODE_MAP.put("510705", new RegionInfo("四川省", "绵阳市", "安州区"));
        CITY_CODE_MAP.put("510722", new RegionInfo("四川省", "绵阳市", "三台县"));
        CITY_CODE_MAP.put("510723", new RegionInfo("四川省", "绵阳市", "盐亭县"));
        CITY_CODE_MAP.put("510725", new RegionInfo("四川省", "绵阳市", "梓潼县"));
        CITY_CODE_MAP.put("510726", new RegionInfo("四川省", "绵阳市", "北川羌族自治县"));
        CITY_CODE_MAP.put("510727", new RegionInfo("四川省", "绵阳市", "平武县"));
        CITY_CODE_MAP.put("510781", new RegionInfo("四川省", "绵阳市", "江油市"));
        
        // ========== 广东省 ==========
        // 广州市
        CITY_CODE_MAP.put("440103", new RegionInfo("广东省", "广州市", "荔湾区"));
        CITY_CODE_MAP.put("440104", new RegionInfo("广东省", "广州市", "越秀区"));
        CITY_CODE_MAP.put("440105", new RegionInfo("广东省", "广州市", "海珠区"));
        CITY_CODE_MAP.put("440106", new RegionInfo("广东省", "广州市", "天河区"));
        CITY_CODE_MAP.put("440111", new RegionInfo("广东省", "广州市", "白云区"));
        CITY_CODE_MAP.put("440112", new RegionInfo("广东省", "广州市", "黄埔区"));
        CITY_CODE_MAP.put("440113", new RegionInfo("广东省", "广州市", "番禺区"));
        CITY_CODE_MAP.put("440114", new RegionInfo("广东省", "广州市", "花都区"));
        CITY_CODE_MAP.put("440115", new RegionInfo("广东省", "广州市", "南沙区"));
        CITY_CODE_MAP.put("440117", new RegionInfo("广东省", "广州市", "从化区"));
        CITY_CODE_MAP.put("440118", new RegionInfo("广东省", "广州市", "增城区"));
        
        // 深圳市
        CITY_CODE_MAP.put("440303", new RegionInfo("广东省", "深圳市", "罗湖区"));
        CITY_CODE_MAP.put("440304", new RegionInfo("广东省", "深圳市", "福田区"));
        CITY_CODE_MAP.put("440305", new RegionInfo("广东省", "深圳市", "南山区"));
        CITY_CODE_MAP.put("440306", new RegionInfo("广东省", "深圳市", "宝安区"));
        CITY_CODE_MAP.put("440307", new RegionInfo("广东省", "深圳市", "龙岗区"));
        CITY_CODE_MAP.put("440308", new RegionInfo("广东省", "深圳市", "盐田区"));
        CITY_CODE_MAP.put("440309", new RegionInfo("广东省", "深圳市", "龙华区"));
        CITY_CODE_MAP.put("440310", new RegionInfo("广东省", "深圳市", "坪山区"));
        CITY_CODE_MAP.put("440311", new RegionInfo("广东省", "深圳市", "光明区"));
        
        // ========== 浙江省 ==========
        // 杭州市
        CITY_CODE_MAP.put("330102", new RegionInfo("浙江省", "杭州市", "上城区"));
        CITY_CODE_MAP.put("330105", new RegionInfo("浙江省", "杭州市", "拱墅区"));
        CITY_CODE_MAP.put("330106", new RegionInfo("浙江省", "杭州市", "西湖区"));
        CITY_CODE_MAP.put("330108", new RegionInfo("浙江省", "杭州市", "滨江区"));
        CITY_CODE_MAP.put("330109", new RegionInfo("浙江省", "杭州市", "萧山区"));
        CITY_CODE_MAP.put("330110", new RegionInfo("浙江省", "杭州市", "余杭区"));
        CITY_CODE_MAP.put("330111", new RegionInfo("浙江省", "杭州市", "富阳区"));
        CITY_CODE_MAP.put("330112", new RegionInfo("浙江省", "杭州市", "临安区"));
        CITY_CODE_MAP.put("330113", new RegionInfo("浙江省", "杭州市", "临平区"));
        CITY_CODE_MAP.put("330114", new RegionInfo("浙江省", "杭州市", "钱塘区"));
        CITY_CODE_MAP.put("330122", new RegionInfo("浙江省", "杭州市", "桐庐县"));
        CITY_CODE_MAP.put("330127", new RegionInfo("浙江省", "杭州市", "淳安县"));
        CITY_CODE_MAP.put("330182", new RegionInfo("浙江省", "杭州市", "建德市"));
        
        // ========== 江苏省 ==========
        // 南京市
        CITY_CODE_MAP.put("320102", new RegionInfo("江苏省", "南京市", "玄武区"));
        CITY_CODE_MAP.put("320104", new RegionInfo("江苏省", "南京市", "秦淮区"));
        CITY_CODE_MAP.put("320105", new RegionInfo("江苏省", "南京市", "建邺区"));
        CITY_CODE_MAP.put("320106", new RegionInfo("江苏省", "南京市", "鼓楼区"));
        CITY_CODE_MAP.put("320111", new RegionInfo("江苏省", "南京市", "浦口区"));
        CITY_CODE_MAP.put("320112", new RegionInfo("江苏省", "南京市", "江北新区"));
        CITY_CODE_MAP.put("320113", new RegionInfo("江苏省", "南京市", "栖霞区"));
        CITY_CODE_MAP.put("320114", new RegionInfo("江苏省", "南京市", "雨花台区"));
        CITY_CODE_MAP.put("320115", new RegionInfo("江苏省", "南京市", "江宁区"));
        CITY_CODE_MAP.put("320116", new RegionInfo("江苏省", "南京市", "六合区"));
        CITY_CODE_MAP.put("320117", new RegionInfo("江苏省", "南京市", "溧水区"));
        CITY_CODE_MAP.put("320118", new RegionInfo("江苏省", "南京市", "高淳区"));
        
        // ========== 湖北省 ==========
        // 武汉市
        CITY_CODE_MAP.put("420102", new RegionInfo("湖北省", "武汉市", "江岸区"));
        CITY_CODE_MAP.put("420103", new RegionInfo("湖北省", "武汉市", "江汉区"));
        CITY_CODE_MAP.put("420104", new RegionInfo("湖北省", "武汉市", "硚口区"));
        CITY_CODE_MAP.put("420105", new RegionInfo("湖北省", "武汉市", "汉阳区"));
        CITY_CODE_MAP.put("420106", new RegionInfo("湖北省", "武汉市", "武昌区"));
        CITY_CODE_MAP.put("420107", new RegionInfo("湖北省", "武汉市", "青山区"));
        CITY_CODE_MAP.put("420111", new RegionInfo("湖北省", "武汉市", "洪山区"));
        CITY_CODE_MAP.put("420112", new RegionInfo("湖北省", "武汉市", "东西湖区"));
        CITY_CODE_MAP.put("420113", new RegionInfo("湖北省", "武汉市", "汉南区"));
        CITY_CODE_MAP.put("420114", new RegionInfo("湖北省", "武汉市", "蔡甸区"));
        CITY_CODE_MAP.put("420115", new RegionInfo("湖北省", "武汉市", "江夏区"));
        CITY_CODE_MAP.put("420116", new RegionInfo("湖北省", "武汉市", "黄陂区"));
        CITY_CODE_MAP.put("420117", new RegionInfo("湖北省", "武汉市", "新洲区"));
        
        // ========== 湖南省 ==========
        // 长沙市
        CITY_CODE_MAP.put("430102", new RegionInfo("湖南省", "长沙市", "芙蓉区"));
        CITY_CODE_MAP.put("430103", new RegionInfo("湖南省", "长沙市", "天心区"));
        CITY_CODE_MAP.put("430104", new RegionInfo("湖南省", "长沙市", "岳麓区"));
        CITY_CODE_MAP.put("430105", new RegionInfo("湖南省", "长沙市", "开福区"));
        CITY_CODE_MAP.put("430111", new RegionInfo("湖南省", "长沙市", "雨花区"));
        CITY_CODE_MAP.put("430112", new RegionInfo("湖南省", "长沙市", "望城区"));
        CITY_CODE_MAP.put("430121", new RegionInfo("湖南省", "长沙市", "长沙县"));
        CITY_CODE_MAP.put("430181", new RegionInfo("湖南省", "长沙市", "浏阳市"));
        CITY_CODE_MAP.put("430182", new RegionInfo("湖南省", "长沙市", "宁乡市"));
    }
    
    /**
     * 根据城市编号获取行政区划信息
     * 
     * @param cityCode 城市编号（如：500102）
     * @return 行政区划信息对象
     */
    public RegionInfo getRegionByCityCode(String cityCode) {
        if (cityCode == null || cityCode.trim().isEmpty()) {
            log.warn("城市编号为空，返回 null");
            return null;
        }
        
        RegionInfo regionInfo = CITY_CODE_MAP.get(cityCode);
        if (regionInfo != null) {
            log.info("匹配到城市：{} -> {}，{}，{}", cityCode, 
                    regionInfo.getProvince(), regionInfo.getCity(), regionInfo.getDistrict());
            return regionInfo;
        }
        
        log.warn("未找到城市编号 {} 对应的行政区划信息", cityCode);
        return null;
    }

    /**
     * 根据城市/区县名称获取城市编号
     * 支持模糊匹配，例如输入“涪陵”可匹配到“涪陵区”的编码
     *
     * @param name 城市或区县名称
     * @return 城市编号，如果未找到则返回 null
     */
    public String getCityCodeByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        String target = name.trim();
        // 优先精确匹配
        for (Map.Entry<String, RegionInfo> entry : CITY_CODE_MAP.entrySet()) {
            RegionInfo info = entry.getValue();
            if (target.equals(info.getCity()) || target.equals(info.getDistrict())) {
                return entry.getKey();
            }
        }
        // 其次模糊匹配
        for (Map.Entry<String, RegionInfo> entry : CITY_CODE_MAP.entrySet()) {
            RegionInfo info = entry.getValue();
            if (info.getCity().contains(target) || info.getDistrict().contains(target)) {
                return entry.getKey();
            }
        }
        log.warn("未找到名称包含 '{}' 的城市编号", target);
        return null;
    }
    
}
