package com.codesroots.imakeapp.core.mapping

import com.codesroots.core.mapping.Mapper

interface ListMapper<in I, out O> : Mapper<List<I>, List<O>>