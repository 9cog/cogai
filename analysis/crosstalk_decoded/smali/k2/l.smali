.class public abstract Lk2/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lh5/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    invoke-static {}, Lh5/h;->a()Lh5/h$a;

    move-result-object v0

    sget-object v1, Lk2/a;->a:Lf5/a;

    invoke-virtual {v0, v1}, Lh5/h$a;->d(Lf5/a;)Lh5/h$a;

    move-result-object v0

    invoke-virtual {v0}, Lh5/h$a;->c()Lh5/h;

    move-result-object v0

    sput-object v0, Lk2/l;->a:Lh5/h;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Ljava/lang/Object;)[B
    .locals 1

    sget-object v0, Lk2/l;->a:Lh5/h;

    invoke-virtual {v0, p0}, Lh5/h;->c(Ljava/lang/Object;)[B

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract b()Ln2/a;
.end method
