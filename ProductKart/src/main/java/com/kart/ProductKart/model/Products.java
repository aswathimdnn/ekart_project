package com.kart.ProductKart.model;

import org.springframework.stereotype.Component;


public class Products {
	
	private Integer prodId;
	private String prodName;
	private String prodDesc;
	private Double prodPrize;
	public Products(Integer prodId, String prodName, String prodDesc, Double prodPrize) {
		super();
		this.prodId = prodId;
		this.prodName = prodName;
		this.prodDesc = prodDesc;
		this.prodPrize = prodPrize;
	}
	public Integer getProdId() {
		return prodId;
	}
	public void setProdId(Integer prodId) {
		this.prodId = prodId;
	}
	public String getProdName() {
		return prodName;
	}
	public void setProdName(String prodName) {
		this.prodName = prodName;
	}
	public String getProdDesc() {
		return prodDesc;
	}
	public void setProdDesc(String prodDesc) {
		this.prodDesc = prodDesc;
	}
	public Double getProdPrize() {
		return prodPrize;
	}
	public void setProdPrize(Double prodPrize) {
		this.prodPrize = prodPrize;
	}
	@Override
	public String toString() {
		return "Products [prodId=" + prodId + ", prodName=" + prodName + ", prodDesc=" + prodDesc + ", prodPrize="
				+ prodPrize + "]";
	}
	
	
}
