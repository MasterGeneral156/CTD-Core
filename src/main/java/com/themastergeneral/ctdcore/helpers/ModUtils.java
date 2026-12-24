/**
	Project:	CTD Core 26.4.1
	File:		com.themastergeneral.ctdcore.helpers.ModUtils
	Author:		TheMasterGeneral
	Website: 	https://github.com/MasterGeneral156/CTD-Core
	License:	MIT License

				Copyright (c) 2026 TheMasterGeneral

				Permission is hereby granted, free of charge, to any person obtaining a copy
				of this software and associated documentation files (the "Software"), to deal
				in the Software without restriction, including without limitation the rights
				to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
				copies of the Software, and to permit persons to whom the Software is
				furnished to do so, subject to the following conditions:

				The above copyright notice and this permission notice shall be included in all
				copies or substantial portions of the Software.

				THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
				IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
				FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
				AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
				LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
				OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
				SOFTWARE.
*/
package com.themastergeneral.ctdcore.helpers;

import java.text.NumberFormat;

import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.internal.BrandingControl;
import org.jetbrains.annotations.NotNull;

public class ModUtils 
{
	/**
	 * Helper function to display a string as a component.
	 * @param string
	 * @return Literal Component
	 * @since 1.19.4-2.3.0
	 */
	public static MutableComponent displayString(String string)
	{
		return Component.literal(string);
	}
	
	/**
	 * Helper function to display a string translation key as a component.
	 * @param string
	 * @return Translatable Component
	 * @since 1.19.4-2.3.0
	 */
	public static MutableComponent displayTranslation(String string)
	{
		return Component.translatable(string);
	}

	/**
	 * Helper function to display a string translation key as a component, including arguments.
	 * @param string
	 * @return Translatable Component
	 * @since 26.3-2.9.7
	 */
	public static MutableComponent displayTranslation(String string, Object... args) {
		return Component.translatable(string, args);
	}
	
	/**
	 * Makes the input number into a friendly readable number (IE: 1K, 200K, 3M, etc.)
	 * @param number
	 * @return Formatted Number (IE: 1K, 200K, 3M)
	 * @since 1.20.2-2.4.5 & 1.20.1-2.4.8
	 */
	public static String returnShortenedNumber(Number number)
	{
		Long numberLong = (Long) number.longValue();
		NumberFormat nf = NumberFormat.getInstance();
		String returned;
		
		if (numberLong < 1000)
	        returned = nf.format(number);
	    else if (numberLong < 1000000L)
	        returned = nf.format(numberLong / 1000L) + "K";
	    else if (numberLong < 1000000000L)
	        returned = nf.format(numberLong / 1000000L) + "M";
	    else if (numberLong < 1000000000000L)
	        returned = nf.format(numberLong / 1000000000L) + "B";
	    else if (numberLong < 1000000000000000L)
	        returned = nf.format(numberLong / 1000000000000L) + "T";
	    else if (numberLong < 1000000000000000000L)
	        returned = nf.format(numberLong / 1000000000000000L) + " Q";
	    else
	        returned = nf.format(number);
	    return returned;
	}
	
	/**
	 * Makes the input number into a friendly readable number (IE: 1,024; 300,000; 42,512,512)
	 * @param number
	 * @return Formatted Number (IE: 1,024; 300,000; 42,512,512)
	 * @since 1.21-2.6.0
	 */
	public static String returnFormattedNumber(Number number)
	{
		return NumberFormat.getInstance().format(number);
	}
	
	/**
	 * Returns the current mod loader.
	 * @return Mod loader as string
	 * @since 1.20.1-2.4.9
	 */
	public static String getLoader()
	{
		return BrandingControl.BRANDING_NAME;
	}
	
	/**
	 * Returns the current mod loader's version.
	 * @return Mod loader version as string
	 * @since 1.20.1-2.4.9
	 */
	public static String getLoaderVersion()
	{
		String version = FMLLoader.class.getPackage().getImplementationVersion();
        return version != null ? version : "Unknown";
	}

	/**
	 * Returns the current Minecraft version
	 * @return Minecraft version as string
	 * @since 1.21-2.6.2
	 */
	public static @NotNull String getMCVersion()
	{
		return SharedConstants.getCurrentVersion().name();
	}

	/**
	 * Create a string progress bar.
	 * @return Minecraft version as string
	 * @since 1.21.1-2.7.0
	 */
	public static String createProgressBar(int current, int max)
	{
		return createProgressBar(current, max, 30);
	}

	/**
	 * Create a string progress bar, with a max bar length specified.
	 * @return Minecraft version as string
	 * @since 1.21.1-2.7.0
	 */
	public static String createProgressBar(int current, int max, int maxLength)
	{
		int barLength = Math.min(max, maxLength);  // Length of the progress bar
		int progress = (int) (((double) current / max) * barLength);

		StringBuilder bar = new StringBuilder();
		bar.append("§r[");
		for (int i = 0; i < barLength; i++) {
			if (i < progress) {
				bar.append("§2|");
			} else {
				bar.append("§4#");
			}
		}
		bar.append("§r]");

		return bar.toString();
	}

	/**
	 * Check to see if the player is holding shift/crouch
	 * @return boolean
	 * @since 1.21.11-2.9.4
	 */
	public static boolean isShiftDown() {
		return Minecraft.getInstance().options.keyShift.isDown();
	}
}
