.class public final Lgww;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lj$/time/format/DateTimeFormatter;

.field public static final b:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "h:mm a"

    .line 2
    .line 3
    invoke-static {v0}, Lj$/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;)Lj$/time/format/DateTimeFormatter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lgww;->a:Lj$/time/format/DateTimeFormatter;

    .line 8
    .line 9
    sget-object v0, Lflh;->a:Llph;

    .line 10
    .line 11
    sput-object v0, Lgww;->b:Llph;

    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
