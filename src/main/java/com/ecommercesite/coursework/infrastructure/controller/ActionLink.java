package com.ecommercesite.coursework.infrastructure.controller;

public class ActionLink {
  private final String href;
  private final String method;

  public ActionLink(String href, String method) {
    this.href = href;
    this.method = method;
  }

  public String getHref() {
    return href;
  }

  public String getMethod() {
    return method;
  }
}
