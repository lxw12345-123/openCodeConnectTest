package com.yupi.yurpc.proxy;

import com.yupi.yurpc.RpcApplication;

import java.lang.reflect.Proxy;

/**
 * 服务代理工厂（工厂模式，用于创建代理对象）
 *
 * @author <a href="https://github.com/liyupi">程序员鱼皮</a>
 * @learn <a href="https://codefather.cn">编程宝典</a>
 * @from <a href="https://yupi.icu">编程导航知识星球</a>
 */
public class ServiceProxyFactory {

    /**
     * 根据服务类获取代理对象
     *
     * @param serviceClass 服务接口类型
     * @param <T>          服务接口泛型
     * @return 代理对象
     */
    public static <T> T getProxy(Class<T> serviceClass) {
        if (RpcApplication.getRpcConfig().isMock()) {
            return getMockProxy(serviceClass);
        }

        return createProxy(serviceClass, new ServiceProxy());
    }

    /**
     * 根据服务类获取 Mock 代理对象
     *
     * @param serviceClass 服务接口类型
     * @param <T>          服务接口泛型
     * @return Mock 代理对象
     */
    public static <T> T getMockProxy(Class<T> serviceClass) {
        return createProxy(serviceClass, new MockServiceProxy());
    }

    /**
     * 统一的代理创建方法，避免重复代码
     */
    @SuppressWarnings("unchecked")
    private static <T> T createProxy(Class<T> serviceClass, java.lang.reflect.InvocationHandler handler) {
        return (T) Proxy.newProxyInstance(
                serviceClass.getClassLoader(),
                new Class[]{serviceClass},
                handler);
    }
}
