package edu.oop.guild.log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GuildLog {

	private static final GuildLog instance = new GuildLog();
	
	public static GuildLog getInstance() {
		
		return instance;
	}
	
	private GuildLog() {} // prevents instantiation from other classes

	private final List<String> entries = new ArrayList<>(); 
	
	public void record(String entry) {
		if (entry == null) {
			throw new NullPointerException();
		}
		
		entries.add(entry);
	}
	
	public List<String> entries() {
		return Collections.unmodifiableList(entries); // prevents external modifications	
	}

	public int size() {
		
		return entries.size();
	}

	public void clear() {
		
		entries.clear();
	}
	
	
}
