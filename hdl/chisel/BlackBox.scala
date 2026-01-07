import chisel3._
import chisel3.util._

// 定义你的 Verilog 模块接口
class MyPEArray extends BlackBox with HasBlackBoxResource {
  val io = IO(new Bundle {
    val clk = Input(Clock())
    val reset = Input(Reset())
    val data_in = Input(UInt(32.W))
    val data_out = Output(UInt(32.W))
    // ... 其他接口
  })
  // 告诉 Chisel 你的 Verilog 文件在哪
  addResource("/vsrc/MyPEArray.v")
}
