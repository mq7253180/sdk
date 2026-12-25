package com.quincy.sdk;

public class Pagination {
	private Integer count;
	private Object data;
	private Integer from;
	private Integer to;
	private Integer pages;
	private Integer page;

	public Pagination(Integer count, Integer page, Integer size) {
		this.count = count;
		this.page = page;
		this.from = size*(page-1)+1;
		this.to = this.from+size-1;
		this.pages = count/size;
		int remainder = count%size;
		if(remainder>0)
			this.pages++;
	}

	public Integer getCount() {
		return count;
	}
	public void setCount(Integer count) {
		this.count = count;
	}
	public Object getData() {
		return data;
	}
	public void setData(Object data) {
		this.data = data;
	}
	public Integer getFrom() {
		return from;
	}
	public void setFrom(Integer from) {
		this.from = from;
	}
	public Integer getTo() {
		return to;
	}
	public void setTo(Integer to) {
		this.to = to;
	}
	public Integer getPages() {
		return pages;
	}
	public void setPages(Integer pages) {
		this.pages = pages;
	}
	public Integer getPage() {
		return page;
	}
	public void setPage(Integer page) {
		this.page = page;
	}
}
