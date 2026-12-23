package com.github.fluentxml4j;

import java.io.Serial;

public class FluentXmlConfigurationException extends RuntimeException
{
	@Serial
	private static final long serialVersionUID = 0xABAD1DEAL;

	public FluentXmlConfigurationException(String message, Throwable cause)
	{
		super(message, cause);
	}

	public FluentXmlConfigurationException(Throwable cause)
	{
		super(cause);
	}
}
