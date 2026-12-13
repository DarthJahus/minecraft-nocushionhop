package net.jahus.nocushionhop;

import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(NoCushionHop.MOD_ID)
public class NoCushionHop {
	public static final String MOD_ID = "nocushionhop";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public NoCushionHop(IEventBus modBus) {
		LOGGER.info("No Cushion Hop loaded — no hopping while seated");
	}
}
