.class public final Lp8/c;
.super Lp8/f;
.source "SourceFile"


# static fields
.field public static final m:Lp8/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lp8/c;

    invoke-direct {v0}, Lp8/c;-><init>()V

    sput-object v0, Lp8/c;->m:Lp8/c;

    return-void
.end method

.method private constructor <init>()V
    .locals 6

    sget v1, Lp8/l;->c:I

    sget v2, Lp8/l;->d:I

    sget-wide v3, Lp8/l;->e:J

    sget-object v5, Lp8/l;->a:Ljava/lang/String;

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lp8/f;-><init>(IIJLjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Dispatchers.Default cannot be closed"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Dispatchers.Default"

    return-object v0
.end method
