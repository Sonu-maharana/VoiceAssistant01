package com.voiceassistant.util;

import com.voiceassistant.model.Intent;
import java.util.List;

public class IntentMatcher {

	public Intent match(String input,List<Intent> intents)
	{
		input = input.toLowerCase(); 
		for(Intent intent : intents)
		{
			for(String keyword : intent.getKeyword())
			{
				if(input.contains(keyword.toLowerCase()))
				{
					return intent;		
				}
			}
		}
		return null;
	}
}
