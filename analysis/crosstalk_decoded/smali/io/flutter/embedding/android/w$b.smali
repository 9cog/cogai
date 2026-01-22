.class public final enum Lio/flutter/embedding/android/w$b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/flutter/embedding/android/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/flutter/embedding/android/w$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/flutter/embedding/android/w$b;

.field public static final enum kDown:Lio/flutter/embedding/android/w$b;

.field public static final enum kRepeat:Lio/flutter/embedding/android/w$b;

.field public static final enum kUp:Lio/flutter/embedding/android/w$b;


# instance fields
.field private value:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lio/flutter/embedding/android/w$b;

    const-string v1, "kDown"

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, Lio/flutter/embedding/android/w$b;-><init>(Ljava/lang/String;IJ)V

    sput-object v0, Lio/flutter/embedding/android/w$b;->kDown:Lio/flutter/embedding/android/w$b;

    new-instance v0, Lio/flutter/embedding/android/w$b;

    const-string v1, "kUp"

    const/4 v2, 0x1

    const-wide/16 v3, 0x1

    invoke-direct {v0, v1, v2, v3, v4}, Lio/flutter/embedding/android/w$b;-><init>(Ljava/lang/String;IJ)V

    sput-object v0, Lio/flutter/embedding/android/w$b;->kUp:Lio/flutter/embedding/android/w$b;

    new-instance v0, Lio/flutter/embedding/android/w$b;

    const-string v1, "kRepeat"

    const/4 v2, 0x2

    const-wide/16 v3, 0x2

    invoke-direct {v0, v1, v2, v3, v4}, Lio/flutter/embedding/android/w$b;-><init>(Ljava/lang/String;IJ)V

    sput-object v0, Lio/flutter/embedding/android/w$b;->kRepeat:Lio/flutter/embedding/android/w$b;

    invoke-static {}, Lio/flutter/embedding/android/w$b;->g()[Lio/flutter/embedding/android/w$b;

    move-result-object v0

    sput-object v0, Lio/flutter/embedding/android/w$b;->$VALUES:[Lio/flutter/embedding/android/w$b;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-wide p3, p0, Lio/flutter/embedding/android/w$b;->value:J

    return-void
.end method

.method private static synthetic g()[Lio/flutter/embedding/android/w$b;
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Lio/flutter/embedding/android/w$b;

    sget-object v1, Lio/flutter/embedding/android/w$b;->kDown:Lio/flutter/embedding/android/w$b;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/embedding/android/w$b;->kUp:Lio/flutter/embedding/android/w$b;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lio/flutter/embedding/android/w$b;->kRepeat:Lio/flutter/embedding/android/w$b;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/flutter/embedding/android/w$b;
    .locals 1

    const-class v0, Lio/flutter/embedding/android/w$b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lio/flutter/embedding/android/w$b;

    return-object p0
.end method

.method public static values()[Lio/flutter/embedding/android/w$b;
    .locals 1

    sget-object v0, Lio/flutter/embedding/android/w$b;->$VALUES:[Lio/flutter/embedding/android/w$b;

    invoke-virtual {v0}, [Lio/flutter/embedding/android/w$b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lio/flutter/embedding/android/w$b;

    return-object v0
.end method


# virtual methods
.method public i()J
    .locals 2

    iget-wide v0, p0, Lio/flutter/embedding/android/w$b;->value:J

    return-wide v0
.end method
