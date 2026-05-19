package com.atv.hc;

import java.util.List;

public record ClienteResponse(String cliente, List<ProdutoDTO> products) {}