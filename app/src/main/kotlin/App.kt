import javax.swing.SwingUtilities
import ui.MainForm

object App {
    @JvmStatic
    fun main(args: Array<String>) {
        SwingUtilities.invokeLater {
            MainForm()
        }
    }
}


