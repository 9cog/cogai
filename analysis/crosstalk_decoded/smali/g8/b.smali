.class final Lg8/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg8/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lg8/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Ly7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final b:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "TT;TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ly7/a;Ly7/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/a<",
            "+TT;>;",
            "Ly7/l<",
            "-TT;+TT;>;)V"
        }
    .end annotation

    const-string v0, "getInitialValue"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getNextValue"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg8/b;->a:Ly7/a;

    iput-object p2, p0, Lg8/b;->b:Ly7/l;

    return-void
.end method

.method public static final synthetic a(Lg8/b;)Ly7/a;
    .locals 0

    iget-object p0, p0, Lg8/b;->a:Ly7/a;

    return-object p0
.end method

.method public static final synthetic b(Lg8/b;)Ly7/l;
    .locals 0

    iget-object p0, p0, Lg8/b;->b:Ly7/l;

    return-object p0
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    new-instance v0, Lg8/b$a;

    invoke-direct {v0, p0}, Lg8/b$a;-><init>(Lg8/b;)V

    return-object v0
.end method
