import java.time.Duration;
import java.time.LocalTime;
import java.util.Objects;

public class CafeTable {

    private TableState state;
    private LocalTime lastChangedAt;

    public CafeTable() {
        this.state = TableState.AVAILABLE;
        this.lastChangedAt = LocalTime.now();
    }

    public void reserve(LocalTime time) {
        Objects.requireNonNull(time, "Čas rezervace nesmí být null.");
        checkExpiration(time);
        state.reserve(this, time);
    }

    public void cancelReservation(LocalTime time) {
        Objects.requireNonNull(time, "Čas zrušení rezervace nesmí být null.");
        checkExpiration(time);
        state.cancelReservation(this, time);
    }

    public void cancelReservation() {
        cancelReservation(LocalTime.now());
    }

    public void occupy(LocalTime time) {
        Objects.requireNonNull(time, "Čas obsazení nesmí být null.");
        checkExpiration(time);
        state.occupy(this, time);
    }

    public void occupy() {
        occupy(LocalTime.now());
    }

    public void release(LocalTime time) {
        Objects.requireNonNull(time, "Čas uvolnění nesmí být null.");
        checkExpiration(time);
        state.release(this, time);
    }

    public void release() {
        release(LocalTime.now());
    }

    public TableState getStatus(LocalTime time) {
        Objects.requireNonNull(time, "Čas nesmí být null.");
        checkExpiration(time);
        return state;
    }

    public TableState getStatus() {
        return getStatus(LocalTime.now());
    }

    private void checkExpiration(LocalTime currentTime) {
        if (state == TableState.RESERVED) {
            long minutesElapsed = minutesBetween(lastChangedAt, currentTime);
            if (minutesElapsed >= 10) {
                transitionTo(TableState.AVAILABLE, currentTime);
            }
        } else if (state == TableState.OCCUPIED) {
            long minutesElapsed = minutesBetween(lastChangedAt, currentTime);
            if (minutesElapsed >= 120) {
                transitionTo(TableState.AVAILABLE, currentTime);
            }
        }
    }

    private long minutesBetween(LocalTime start, LocalTime end) {
        Duration duration = Duration.between(start, end);
        if (duration.isNegative()) {
            duration = duration.plusHours(24);
        }
        return duration.toMinutes();
    }

    private void transitionTo(TableState newState, LocalTime time) {
        this.state = newState;
        this.lastChangedAt = time;
    }

    public enum TableState {
        AVAILABLE {
            @Override
            void reserve(CafeTable table, LocalTime time) {
                table.transitionTo(RESERVED, time);
            }

            @Override
            void occupy(CafeTable table, LocalTime time) {
                table.transitionTo(OCCUPIED, time);
            }

            @Override
            void cancelReservation(CafeTable table, LocalTime time) {
                throw new IllegalStateException("Stůl je volný, není co rušit.");
            }

            @Override
            void release(CafeTable table, LocalTime time) {
                throw new IllegalStateException("Stůl už je volný.");
            }
        },

        RESERVED {
            @Override
            void reserve(CafeTable table, LocalTime time) {
                throw new IllegalStateException("Stůl je již rezervován.");
            }

            @Override
            void occupy(CafeTable table, LocalTime time) {
                table.transitionTo(OCCUPIED, time);
            }

            @Override
            void cancelReservation(CafeTable table, LocalTime time) {
                table.transitionTo(AVAILABLE, time);
            }

            @Override
            void release(CafeTable table, LocalTime time) {
                throw new IllegalStateException("Rezervovaný stůl nelze uvolnit přes release(), použij zrušení rezervace.");
            }
        },

        OCCUPIED {
            @Override
            void reserve(CafeTable table, LocalTime time) {
                throw new IllegalStateException("Obsazený stůl nelze rezervovat.");
            }

            @Override
            void occupy(CafeTable table, LocalTime time) {
                throw new IllegalStateException("Stůl je již obsazen.");
            }

            @Override
            void cancelReservation(CafeTable table, LocalTime time) {
                throw new IllegalStateException("Obsazený stůl nemá aktivní rezervaci.");
            }

            @Override
            void release(CafeTable table, LocalTime time) {
                table.transitionTo(AVAILABLE, time);
            }
        };

        abstract void reserve(CafeTable table, LocalTime time);
        abstract void occupy(CafeTable table, LocalTime time);
        abstract void cancelReservation(CafeTable table, LocalTime time);
        abstract void release(CafeTable table, LocalTime time);
    }
}