package edu.campus.booking.booking;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class BookingSaveGateTestConfiguration {

	static final long SAVE_GATE_TIMEOUT_MILLIS = 1000;

	private static CyclicBarrier saveGate = new CyclicBarrier(2);

	public static void resetSaveGate() {
		saveGate = new CyclicBarrier(2);
	}

	@Bean
	public static BeanPostProcessor gateBookingSaves() {
		return new BeanPostProcessor() {
			@Override
			public Object postProcessAfterInitialization(Object bean, String beanName) {
				if (!(bean instanceof BookingRepository repository)) {
					return bean;
				}
				return Proxy.newProxyInstance(BookingRepository.class.getClassLoader(),
					new Class<?>[] { BookingRepository.class }, (proxy, method, args) -> {
						if (method.getName().equals("save")) {
							awaitPartnerOrTimeout();
						}
						try {
							return method.invoke(repository, args);
						}
						catch (InvocationTargetException ex) {
							throw ex.getCause();
						}
					});
			}
		};
	}

	private static void awaitPartnerOrTimeout() {
		try {
			saveGate.await(SAVE_GATE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
		}
		catch (TimeoutException | BrokenBarrierException ignored) {
			// The other request is waiting on the Room row lock; let this insert proceed.
		}
		catch (InterruptedException ex) {
			Thread.currentThread().interrupt();
			throw new IllegalStateException("Interrupted while waiting to save a Booking", ex);
		}
	}

}
