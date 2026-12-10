package com.ssqm.portal.model.interfaces;

import com.ssqm.portal.model.valueobjects.OrigemExterna;
import com.ssqm.portal.model.valueobjects.OrigemInterna;

public sealed interface OrigemAproveitamento permits OrigemInterna, OrigemExterna {
}