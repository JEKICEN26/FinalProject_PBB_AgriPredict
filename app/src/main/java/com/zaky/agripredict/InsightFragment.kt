package com.zaky.agripredict

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.zaky.agripredict.databinding.FragmentInsightBinding

class InsightFragment : Fragment() {
    private var _binding: FragmentInsightBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInsightBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPriceChart()
    }

    private fun setupPriceChart() {
        val entries = listOf(
            Entry(1f, 12000f),
            Entry(2f, 12500f),
            Entry(3f, 11000f),
            Entry(4f, 13000f),
            Entry(5f, 14500f),
            Entry(6f, 14000f),
            Entry(7f, 16000f)
        )

        val dataSet = LineDataSet(entries, "Harga Tomat (Rp)").apply {
            color = Color.parseColor("#4CAF50")
            setCircleColor(Color.parseColor("#4CAF50"))
            lineWidth = 2f
            circleRadius = 4f
            setDrawValues(false)
            mode = LineDataSet.Mode.CUBIC_BEZIER
            setDrawFilled(true)
            fillColor = Color.parseColor("#4CAF50")
            fillAlpha = 50
        }

        binding.priceChart.apply {
            data = LineData(dataSet)
            description.isEnabled = false
            xAxis.isEnabled = false
            axisRight.isEnabled = false
            animateX(1000)
            invalidate()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
