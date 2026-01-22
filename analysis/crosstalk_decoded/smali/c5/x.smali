.class final synthetic Lc5/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj5/a;


# static fields
.field private static final a:Lc5/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc5/x;

    invoke-direct {v0}, Lc5/x;-><init>()V

    sput-object v0, Lc5/x;->a:Lc5/x;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b()Lj5/a;
    .locals 1

    sget-object v0, Lc5/x;->a:Lc5/x;

    return-object v0
.end method


# virtual methods
.method public a(Lj5/b;)V
    .locals 0

    invoke-static {p1}, Lc5/z;->b(Lj5/b;)V

    return-void
.end method
