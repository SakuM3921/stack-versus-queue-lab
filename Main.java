import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 * Stack Versus Queue Lab
 * ----------------------
 * A beginner-friendly Java Swing desktop application that visually
 * demonstrates the difference between a Stack (LIFO) and a Queue (FIFO).
 *
 * Compile : javac Main.java
 * Run     : java Main
 */
public class Main extends JFrame {

    // -----------------------------------------------------------------------
    // Colour palette – dark modern theme
    // -----------------------------------------------------------------------
    private static final Color BG_DARK        = new Color(18,  18,  30);
    private static final Color BG_PANEL       = new Color(28,  28,  45);
    private static final Color BG_CARD        = new Color(38,  38,  60);
    private static final Color BG_ITEM_STACK  = new Color(72,  52, 140);
    private static final Color BG_ITEM_QUEUE  = new Color(30, 100, 160);
    private static final Color BG_TOP_FRONT   = new Color(230,  80,  80);
    private static final Color BG_REAR        = new Color(255, 160,  30);
    private static final Color BG_BTN_ADD     = new Color(46, 160,  67);
    private static final Color BG_BTN_REMOVE  = new Color(210,  60,  60);
    private static final Color BG_BTN_CLEAR   = new Color(140,  90,  20);
    private static final Color BG_BTN_RESET   = new Color(80,   50, 180);
    private static final Color FG_LIGHT       = new Color(220, 220, 240);
    private static final Color FG_MUTED       = new Color(140, 140, 170);
    private static final Color FG_LABEL       = new Color(180, 180, 220);
    private static final Color ACCENT_STACK   = new Color(150, 100, 255);
    private static final Color ACCENT_QUEUE   = new Color( 60, 160, 255);
    private static final Color MSG_OK         = new Color( 80, 200, 120);
    private static final Color MSG_WARN       = new Color(255, 180,  50);
    private static final Color MSG_ERR        = new Color(255,  80,  80);

    // -----------------------------------------------------------------------
    // Data structures
    // -----------------------------------------------------------------------
    /** Stack backed by an ArrayDeque used as a LIFO structure. */
    private final Deque<String> stack = new ArrayDeque<>();

    /** Queue backed by an ArrayDeque used as a FIFO structure. */
    private final Queue<String> queue = new ArrayDeque<>();

    // -----------------------------------------------------------------------
    // Stack UI widgets
    // -----------------------------------------------------------------------
    private JTextField stackInput;
    private JPanel     stackItemsPanel;
    private JLabel     stackCountLabel;
    private JLabel     stackMessageLabel;

    // -----------------------------------------------------------------------
    // Queue UI widgets
    // -----------------------------------------------------------------------
    private JTextField queueInput;
    private JPanel     queueItemsPanel;
    private JLabel     queueCountLabel;
    private JLabel     queueMessageLabel;

    // -----------------------------------------------------------------------
    // Shared status bar
    // -----------------------------------------------------------------------
    private JLabel statusBar;

    // =======================================================================
    // Constructor – builds the entire UI
    // =======================================================================
    public Main() {
        super("Stack Versus Queue Lab");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 780);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);

        // Root content pane
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG_DARK);
        setContentPane(root);

        root.add(buildHeader(),     BorderLayout.NORTH);
        root.add(buildMainArea(),   BorderLayout.CENTER);
        root.add(buildFooter(),     BorderLayout.SOUTH);

        // Initial display refresh
        refreshStack();
        refreshQueue();
    }

    // =======================================================================
    // Header
    // =======================================================================
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(12, 12, 22));
        header.setBorder(BorderFactory.createEmptyBorder(14, 24, 14, 24));

        JLabel title = new JLabel("⚡  Stack  Versus  Queue  Lab");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(FG_LIGHT);

        JLabel subtitle = new JLabel("Interactive LIFO vs FIFO Data-Structure Explorer");
        subtitle.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        subtitle.setForeground(FG_MUTED);

        JPanel text = new JPanel(new GridLayout(2, 1, 0, 2));
        text.setOpaque(false);
        text.add(title);
        text.add(subtitle);

        header.add(text, BorderLayout.WEST);
        return header;
    }

    // =======================================================================
    // Main area  (left stack | right queue | bottom edu + reset)
    // =======================================================================
    private JPanel buildMainArea() {
        JPanel main = new JPanel(new BorderLayout(14, 14));
        main.setBackground(BG_DARK);
        main.setBorder(BorderFactory.createEmptyBorder(10, 14, 6, 14));

        // Two side-by-side panels
        JPanel columns = new JPanel(new GridLayout(1, 2, 14, 0));
        columns.setOpaque(false);
        columns.add(buildStackPanel());
        columns.add(buildQueuePanel());

        // Bottom row: educational section + reset-all button
        JPanel bottom = new JPanel(new BorderLayout(12, 0));
        bottom.setOpaque(false);
        bottom.add(buildEducationPanel(), BorderLayout.CENTER);
        bottom.add(buildResetButton(),    BorderLayout.EAST);

        main.add(columns, BorderLayout.CENTER);
        main.add(bottom,  BorderLayout.SOUTH);
        return main;
    }

    // =======================================================================
    // STACK panel
    // =======================================================================
    private JPanel buildStackPanel() {
        JPanel outer = createCard(ACCENT_STACK);

        // --- Title ---
        JLabel title = new JLabel("STACK  (LIFO — Last In, First Out)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 15));
        title.setForeground(ACCENT_STACK);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        outer.add(title, BorderLayout.NORTH);

        // --- Centre: items display + controls ---
        JPanel centre = new JPanel(new BorderLayout(0, 8));
        centre.setOpaque(false);

        // Items scroll area
        stackItemsPanel = new JPanel();
        stackItemsPanel.setLayout(new BoxLayout(stackItemsPanel, BoxLayout.Y_AXIS));
        stackItemsPanel.setBackground(BG_CARD);
        stackItemsPanel.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        JScrollPane scroll = new JScrollPane(stackItemsPanel);
        scroll.setPreferredSize(new Dimension(0, 280));
        scroll.setBorder(BorderFactory.createLineBorder(ACCENT_STACK, 1));
        scroll.getViewport().setBackground(BG_CARD);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        stackCountLabel = infoLabel("Items: 0");
        stackMessageLabel = msgLabel("Stack is empty.", FG_MUTED);

        JPanel infoRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        infoRow.setOpaque(false);
        infoRow.add(stackCountLabel);
        infoRow.add(stackMessageLabel);

        centre.add(infoRow,  BorderLayout.NORTH);
        centre.add(scroll,   BorderLayout.CENTER);

        // --- Controls ---
        stackInput = styledTextField("Enter item...");

        JButton pushBtn  = styledButton("Push  ▲",  BG_BTN_ADD,    "Add an item on top of the stack (Push)");
        JButton popBtn   = styledButton("Pop   ▼",  BG_BTN_REMOVE, "Remove the top item from the stack (Pop)");
        JButton clearBtn = styledButton("Clear",    BG_BTN_CLEAR,  "Remove all items from the stack");

        // Event listeners
        pushBtn.addActionListener(e -> doPush());
        popBtn.addActionListener(e  -> doPop());
        clearBtn.addActionListener(e -> doClearStack());

        // Also push on Enter key in the text field
        stackInput.addActionListener(e -> doPush());

        JPanel btnRow = new JPanel(new GridLayout(1, 3, 6, 0));
        btnRow.setOpaque(false);
        btnRow.add(pushBtn);
        btnRow.add(popBtn);
        btnRow.add(clearBtn);

        JPanel controls = new JPanel(new BorderLayout(0, 6));
        controls.setOpaque(false);
        controls.add(stackInput, BorderLayout.NORTH);
        controls.add(btnRow,     BorderLayout.CENTER);

        centre.add(controls, BorderLayout.SOUTH);

        outer.add(centre, BorderLayout.CENTER);
        return outer;
    }

    // =======================================================================
    // QUEUE panel
    // =======================================================================
    private JPanel buildQueuePanel() {
        JPanel outer = createCard(ACCENT_QUEUE);

        // --- Title ---
        JLabel title = new JLabel("QUEUE  (FIFO — First In, First Out)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 15));
        title.setForeground(ACCENT_QUEUE);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        outer.add(title, BorderLayout.NORTH);

        // --- Centre ---
        JPanel centre = new JPanel(new BorderLayout(0, 8));
        centre.setOpaque(false);

        // Items scroll area
        queueItemsPanel = new JPanel();
        queueItemsPanel.setLayout(new BoxLayout(queueItemsPanel, BoxLayout.Y_AXIS));
        queueItemsPanel.setBackground(BG_CARD);
        queueItemsPanel.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        JScrollPane scroll = new JScrollPane(queueItemsPanel);
        scroll.setPreferredSize(new Dimension(0, 280));
        scroll.setBorder(BorderFactory.createLineBorder(ACCENT_QUEUE, 1));
        scroll.getViewport().setBackground(BG_CARD);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        queueCountLabel   = infoLabel("Items: 0");
        queueMessageLabel = msgLabel("Queue is empty.", FG_MUTED);

        JPanel infoRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        infoRow.setOpaque(false);
        infoRow.add(queueCountLabel);
        infoRow.add(queueMessageLabel);

        centre.add(infoRow, BorderLayout.NORTH);
        centre.add(scroll,  BorderLayout.CENTER);

        // --- Controls ---
        queueInput = styledTextField("Enter item...");

        JButton enqueueBtn = styledButton("Enqueue  ▶",  BG_BTN_ADD,    "Add an item at the rear of the queue (Enqueue)");
        JButton dequeueBtn = styledButton("Dequeue  ◀",  BG_BTN_REMOVE, "Remove the front item from the queue (Dequeue)");
        JButton clearBtn   = styledButton("Clear",       BG_BTN_CLEAR,  "Remove all items from the queue");

        enqueueBtn.addActionListener(e -> doEnqueue());
        dequeueBtn.addActionListener(e -> doDequeue());
        clearBtn.addActionListener(e   -> doClearQueue());
        queueInput.addActionListener(e -> doEnqueue());

        JPanel btnRow = new JPanel(new GridLayout(1, 3, 6, 0));
        btnRow.setOpaque(false);
        btnRow.add(enqueueBtn);
        btnRow.add(dequeueBtn);
        btnRow.add(clearBtn);

        JPanel controls = new JPanel(new BorderLayout(0, 6));
        controls.setOpaque(false);
        controls.add(queueInput, BorderLayout.NORTH);
        controls.add(btnRow,     BorderLayout.CENTER);

        centre.add(controls, BorderLayout.SOUTH);

        outer.add(centre, BorderLayout.CENTER);
        return outer;
    }

    // =======================================================================
    // Educational section
    // =======================================================================
    private JPanel buildEducationPanel() {
        JPanel card = new JPanel(new GridLayout(1, 2, 12, 0));
        card.setBackground(BG_PANEL);
        card.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(new Color(60, 60, 90), 1),
            BorderFactory.createEmptyBorder(10, 14, 10, 14)
        ));

        // Stack explanation
        JPanel stackInfo = new JPanel(new BorderLayout(0, 4));
        stackInfo.setOpaque(false);
        JLabel sh = new JLabel("Stack  (LIFO)");
        sh.setFont(new Font("Segoe UI", Font.BOLD, 13));
        sh.setForeground(ACCENT_STACK);
        JTextArea st = eduText(
            "Last In, First Out — the most recently added item is\n" +
            "always the first one removed.\n\n" +
            "Example:  Push A → Push B → Push C\n" +
            "  Pop gives C, then B, then A."
        );
        stackInfo.add(sh, BorderLayout.NORTH);
        stackInfo.add(st, BorderLayout.CENTER);

        // Queue explanation
        JPanel queueInfo = new JPanel(new BorderLayout(0, 4));
        queueInfo.setOpaque(false);
        JLabel qh = new JLabel("Queue  (FIFO)");
        qh.setFont(new Font("Segoe UI", Font.BOLD, 13));
        qh.setForeground(ACCENT_QUEUE);
        JTextArea qt = eduText(
            "First In, First Out — the oldest item added is\n" +
            "always the first one removed.\n\n" +
            "Example:  Enqueue A → Enqueue B → Enqueue C\n" +
            "  Dequeue gives A, then B, then C."
        );
        queueInfo.add(qh, BorderLayout.NORTH);
        queueInfo.add(qt, BorderLayout.CENTER);

        card.add(stackInfo);
        card.add(queueInfo);
        return card;
    }

    /** Returns the "Reset All" button wrapped in a panel. */
    private JPanel buildResetButton() {
        JButton resetBtn = styledButton("↺  Reset All", BG_BTN_RESET,
            "Clear both the stack and the queue");
        resetBtn.setPreferredSize(new Dimension(130, 0));
        resetBtn.addActionListener(e -> doResetAll());

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.add(resetBtn, BorderLayout.CENTER);
        return wrap;
    }

    // =======================================================================
    // Footer / status bar
    // =======================================================================
    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(10, 10, 20));
        footer.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));

        statusBar = new JLabel("Ready — use the panels above to explore Stack and Queue behaviour.");
        statusBar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusBar.setForeground(FG_MUTED);

        JLabel version = new JLabel("Stack Versus Queue Lab  v1.0");
        version.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        version.setForeground(new Color(70, 70, 100));

        footer.add(statusBar, BorderLayout.WEST);
        footer.add(version,   BorderLayout.EAST);
        return footer;
    }

    // =======================================================================
    // Stack operations
    // =======================================================================

    /** Push: add the text-field value on top of the stack. */
    private void doPush() {
        String item = stackInput.getText().trim();
        if (item.isEmpty()) {
            setStatus("Push cancelled — please enter a value first.", MSG_WARN);
            return;
        }
        stack.push(item);       // Deque.push() adds to the front (top of stack)
        stackInput.setText("");
        setStatus("Pushed  \"" + item + "\"  onto the stack. New size: " + stack.size(), MSG_OK);
        refreshStack();
    }

    /** Pop: remove and display the top element of the stack. */
    private void doPop() {
        if (stack.isEmpty()) {
            setStatus("Pop failed — the stack is already empty!", MSG_ERR);
            return;
        }
        String removed = stack.pop();   // Deque.pop() removes from the front (top)
        setStatus("Popped  \"" + removed + "\"  from the stack. Remaining: " + stack.size(), MSG_OK);
        refreshStack();
    }

    /** Clear: remove every item from the stack. */
    private void doClearStack() {
        if (stack.isEmpty()) {
            setStatus("Stack is already empty — nothing to clear.", MSG_WARN);
            return;
        }
        int count = stack.size();
        stack.clear();
        setStatus("Stack cleared — " + count + " item(s) removed.", MSG_OK);
        refreshStack();
    }

    // =======================================================================
    // Queue operations
    // =======================================================================

    /** Enqueue: add the text-field value at the rear of the queue. */
    private void doEnqueue() {
        String item = queueInput.getText().trim();
        if (item.isEmpty()) {
            setStatus("Enqueue cancelled — please enter a value first.", MSG_WARN);
            return;
        }
        queue.offer(item);      // Queue.offer() adds to the tail
        queueInput.setText("");
        setStatus("Enqueued  \"" + item + "\"  into the queue. New size: " + queue.size(), MSG_OK);
        refreshQueue();
    }

    /** Dequeue: remove and display the front element of the queue. */
    private void doDequeue() {
        if (queue.isEmpty()) {
            setStatus("Dequeue failed — the queue is already empty!", MSG_ERR);
            return;
        }
        String removed = queue.poll();  // Queue.poll() removes from the head
        setStatus("Dequeued  \"" + removed + "\"  from the queue. Remaining: " + queue.size(), MSG_OK);
        refreshQueue();
    }

    /** Clear: remove every item from the queue. */
    private void doClearQueue() {
        if (queue.isEmpty()) {
            setStatus("Queue is already empty — nothing to clear.", MSG_WARN);
            return;
        }
        int count = queue.size();
        queue.clear();
        setStatus("Queue cleared — " + count + " item(s) removed.", MSG_OK);
        refreshQueue();
    }

    /** Reset All: clear both the stack and the queue. */
    private void doResetAll() {
        stack.clear();
        queue.clear();
        stackInput.setText("");
        queueInput.setText("");
        setStatus("Reset complete — both the stack and queue have been cleared.", MSG_OK);
        refreshStack();
        refreshQueue();
    }

    // =======================================================================
    // Visual refresh helpers
    // =======================================================================

    /**
     * Rebuild the stack items panel.
     * Items are shown top-to-bottom so the TOP element appears first.
     */
    private void refreshStack() {
        stackItemsPanel.removeAll();

        if (stack.isEmpty()) {
            JLabel empty = new JLabel("  (stack is empty)");
            empty.setFont(new Font("Segoe UI", Font.ITALIC, 13));
            empty.setForeground(FG_MUTED);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            stackItemsPanel.add(Box.createVerticalGlue());
            stackItemsPanel.add(empty);
            stackItemsPanel.add(Box.createVerticalGlue());
            stackCountLabel.setText("Items: 0");
            stackMessageLabel.setText("Stack is empty.");
            stackMessageLabel.setForeground(FG_MUTED);
        } else {
            // Deque stores newest first, so iterating gives top → bottom
            boolean isTop = true;
            for (String item : stack) {
                stackItemsPanel.add(buildStackItemCell(item, isTop));
                stackItemsPanel.add(Box.createRigidArea(new Dimension(0, 4)));
                isTop = false;
            }
            stackItemsPanel.add(Box.createVerticalGlue());

            stackCountLabel.setText("Items: " + stack.size());
            stackMessageLabel.setText("TOP: \"" + stack.peek() + "\"");
            stackMessageLabel.setForeground(MSG_OK);
        }

        stackItemsPanel.revalidate();
        stackItemsPanel.repaint();
    }

    /**
     * Rebuild the queue items panel.
     * Items are shown top-to-bottom: FRONT (head) first, REAR (tail) last.
     */
    private void refreshQueue() {
        queueItemsPanel.removeAll();

        if (queue.isEmpty()) {
            JLabel empty = new JLabel("  (queue is empty)");
            empty.setFont(new Font("Segoe UI", Font.ITALIC, 13));
            empty.setForeground(FG_MUTED);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            queueItemsPanel.add(Box.createVerticalGlue());
            queueItemsPanel.add(empty);
            queueItemsPanel.add(Box.createVerticalGlue());
            queueCountLabel.setText("Items: 0");
            queueMessageLabel.setText("Queue is empty.");
            queueMessageLabel.setForeground(FG_MUTED);
        } else {
            // Convert queue to an array to know which element is the rear
            Object[] items = queue.toArray();
            for (int i = 0; i < items.length; i++) {
                boolean isFront = (i == 0);
                boolean isRear  = (i == items.length - 1);
                queueItemsPanel.add(buildQueueItemCell(items[i].toString(), isFront, isRear));
                queueItemsPanel.add(Box.createRigidArea(new Dimension(0, 4)));
            }
            queueItemsPanel.add(Box.createVerticalGlue());

            // toArray() iterates head→tail for ArrayDeque as a Queue
            String frontItem = ((ArrayDeque<String>) queue).peekFirst();
            String rearItem  = ((ArrayDeque<String>) queue).peekLast();
            queueCountLabel.setText("Items: " + queue.size());
            queueMessageLabel.setText("FRONT: \"" + frontItem + "\"  |  REAR: \"" + rearItem + "\"");
            queueMessageLabel.setForeground(MSG_OK);
        }

        queueItemsPanel.revalidate();
        queueItemsPanel.repaint();
    }

    // =======================================================================
    // Item cell builders
    // =======================================================================

    /** Creates one coloured row for a stack item. */
    private JPanel buildStackItemCell(String text, boolean isTop) {
        JPanel cell = new JPanel(new BorderLayout(8, 0));
        cell.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cell.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        cell.setBackground(isTop ? BG_TOP_FRONT : BG_ITEM_STACK);

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(Color.WHITE);

        JLabel badge = new JLabel(isTop ? "◀ TOP" : "");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(new Color(255, 220, 100));

        cell.add(label, BorderLayout.WEST);
        cell.add(badge, BorderLayout.EAST);
        return cell;
    }

    /** Creates one coloured row for a queue item. */
    private JPanel buildQueueItemCell(String text, boolean isFront, boolean isRear) {
        JPanel cell = new JPanel(new BorderLayout(8, 0));
        cell.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cell.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));

        // Colour priority: FRONT > REAR > normal
        if (isFront) {
            cell.setBackground(BG_TOP_FRONT);
        } else if (isRear) {
            cell.setBackground(BG_REAR);
        } else {
            cell.setBackground(BG_ITEM_QUEUE);
        }

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(Color.WHITE);

        String badgeText = isFront ? "◀ FRONT" : (isRear ? "REAR ▶" : "");
        JLabel badge = new JLabel(badgeText);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(new Color(255, 240, 150));

        cell.add(label, BorderLayout.WEST);
        cell.add(badge, BorderLayout.EAST);
        return cell;
    }

    // =======================================================================
    // Status bar
    // =======================================================================
    private void setStatus(String message, Color colour) {
        statusBar.setText(message);
        statusBar.setForeground(colour);
    }

    // =======================================================================
    // Widget factory helpers (keep the panel-building code concise)
    // =======================================================================

    /** A card panel with a coloured top border. */
    private JPanel createCard(Color accentColour) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(BG_PANEL);
        card.setBorder(new CompoundBorder(
            new MatteBorder(3, 0, 0, 0, accentColour),
            new CompoundBorder(
                BorderFactory.createLineBorder(new Color(55, 55, 80), 1),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)
            )
        ));
        return card;
    }

    /** A styled single-line text field. */
    private JTextField styledTextField(String placeholder) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setForeground(FG_LIGHT);
        tf.setBackground(BG_CARD);
        tf.setCaretColor(FG_LIGHT);
        tf.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 120), 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        // Simple placeholder behaviour
        tf.setToolTipText(placeholder);
        tf.setText(placeholder);
        tf.setForeground(FG_MUTED);
        tf.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                if (tf.getText().equals(placeholder)) {
                    tf.setText("");
                    tf.setForeground(FG_LIGHT);
                }
            }
            @Override public void focusLost(FocusEvent e) {
                if (tf.getText().isEmpty()) {
                    tf.setText(placeholder);
                    tf.setForeground(FG_MUTED);
                }
            }
        });
        return tf;
    }

    /**
     * Returns the actual user text from a styled text field,
     * treating the placeholder string as empty.
     */
    // Note: getText() is called directly in operations; placeholder check is in doPush/doEnqueue

    /** A styled rounded-ish button. */
    private JButton styledButton(String text, Color bg, String tooltip) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                                    RenderingHints.VALUE_ANTIALIAS_ON);
                // Draw filled rounded rectangle as button background
                g2.setColor(getModel().isPressed()  ? bg.darker().darker() :
                             getModel().isRollover() ? bg.brighter()        : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setOpaque(false);           // let paintComponent handle the fill
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setToolTipText(tooltip);
        btn.setBorder(BorderFactory.createEmptyBorder(7, 12, 7, 12));
        return btn;
    }

    /** A small informational label. */
    private JLabel infoLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(FG_LABEL);
        return lbl;
    }

    /** A colour-coded status/message label. */
    private JLabel msgLabel(String text, Color colour) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lbl.setForeground(colour);
        return lbl;
    }

    /** A non-editable, transparent JTextArea used for educational text. */
    private JTextArea eduText(String content) {
        JTextArea ta = new JTextArea(content);
        ta.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        ta.setForeground(FG_LABEL);
        ta.setBackground(new Color(0, 0, 0, 0));
        ta.setOpaque(false);
        ta.setEditable(false);
        ta.setFocusable(false);
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
        return ta;
    }

    // =======================================================================
    // Entry point
    // =======================================================================
    public static void main(String[] args) {
        /*
         * Schedule the GUI construction on the Event Dispatch Thread (EDT)
         * as required by Swing's single-threaded model.
         */
        SwingUtilities.invokeLater(() -> {
            // Try to use the system look-and-feel for native window decorations
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) { /* fall back to default L&F */ }

            new Main().setVisible(true);
        });
    }
}
