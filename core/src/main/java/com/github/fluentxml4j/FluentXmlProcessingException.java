package com.github.fluentxml4j;

import java.io.Serial;

public class FluentXmlProcessingException extends RuntimeException
{
	@Serial
	private static final long serialVersionUID = 0xBADC0DEDL;

	public FluentXmlProcessingException(String message, Throwable cause)
	{
		super(message, cause);
	}

	public FluentXmlProcessingException(String message)
	{
		super(message);
	}

	public FluentXmlProcessingException(Throwable cause)
	{
		super(cause);
	}
}
