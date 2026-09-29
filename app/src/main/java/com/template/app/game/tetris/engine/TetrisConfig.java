package com.template.app.game.tetris.engine;

/**
 * 拖拽方块全部可调数值的唯一出处。
 * <p>
 * 这里的每个常量都对应 GDD（docs/02-gdd-drag-tetris.md）调参表中的一行，
 * 调平衡时只改这里，不要把魔法数字散落到逻辑代码中。
 * <p>
 * <b>纯 Java，不得依赖 android.* —— 见 ADR-003。</b>
 */
public final class TetrisConfig {

    private TetrisConfig() {
        // 常量类禁止实例化
    }

    /**
     * 棋盘列数。
     * <p>
     * 格子尺寸是<b>自适应</b>的：{@code TetrisGeometry.layout} 取
     * {@code min(可用宽 / 列数, 可用高 / (行数 + 托盘跨度))}，
     * 因此加宽棋盘不会让格子溢出——常见屏幕上约束来自高度，
     * 加宽后格子大小不变、棋盘更宽（两侧留白更少）。
     */
    public static final int BOARD_WIDTH = 12;

    /** 棋盘行数 */
    public static final int BOARD_HEIGHT = 20;

    /** 托盘槽位数（放置一块即补齐该槽，见 GDD 机制 3） */
    public static final int TRAY_SIZE = 3;

    /**
     * 每消除一行的基础分。
     * <p>
     * <b>注意：放置方块本身不得分。</b>分数只来源于消行，
     * 这样"消行"是玩家唯一的目标，核心循环不被稀释。
     */
    public static final int LINE_SCORE = 100;

    /**
     * 一次消除多行的<b>额外奖励</b>，下标 = 本次消除行数。
     * <p>
     * 单次消 n 行的合计 = {@code n × LINE_SCORE + MULTI_BONUS[n]}（再 × level）：
     * <pre>
     *   1 行 → 100
     *   2 行 → 200 + 200 = 400
     *   3 行 → 300 + 500 = 800
     *   4 行 → 400 + 900 = 1300
     * </pre>
     * 对比"分 n 次各消 1 行"（n × 100），激励倍率为 1 / 2.0 / 2.67 / 3.25。
     * 倍率足够让玩家愿意为了凑 4 行而冒险留坑，但不至于让非 4 行玩法失去价值
     * （凑 4 行需长期空出一列，风险高，理应获得高回报）。
     */
    public static final int[] MULTI_BONUS = {0, 0, 200, 500, 900};

    /**
     * 连击奖励单位（第 n 连击奖励 = (n-1) × COMBO_UNIT × level）。
     * <p>
     * "什么算一次连击"由 {@link #COMBO_MIN_LINES} 定义，不是"消了行就算"。
     */
    public static final int COMBO_UNIT = 50;

    /**
     * 计入连击的<b>最小单次消除行数</b>。
     * <p>
     * 连击奖励的是"一次性多消"，而不是"连续几次都消了行"：
     * <b>连续两次各消 1 行只算两次普通消行，不算连击</b>。
     * 取 2 与 {@link #MULTI_BONUS} 的起奖点（2 行起才有多行奖励）一致，语义统一。
     */
    public static final int COMBO_MIN_LINES = 2;

    /** 每消除多少行升 1 级 */
    public static final int LEVEL_LINES = 10;
}
