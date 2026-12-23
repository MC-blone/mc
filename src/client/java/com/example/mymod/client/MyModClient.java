package com.example.mymod.client;

import net.fabricmc.api.ClientModInitializer;

import com.example.mymod.MyMod;

public class MyModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Client-only initialization code goes here.
		MyMod.LOGGER.info("My Mod client initialized");
	}
}
