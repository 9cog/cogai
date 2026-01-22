.class public final Lg8/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg8/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lg8/c<",
        "TR;>;"
    }
.end annotation


# instance fields
.field private final a:Lg8/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg8/c<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final b:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "TT;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lg8/c;Ly7/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/c<",
            "+TT;>;",
            "Ly7/l<",
            "-TT;+TR;>;)V"
        }
    .end annotation

    const-string v0, "sequence"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "transformer"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg8/j;->a:Lg8/c;

    iput-object p2, p0, Lg8/j;->b:Ly7/l;

    return-void
.end method

.method public static final synthetic a(Lg8/j;)Lg8/c;
    .locals 0

    iget-object p0, p0, Lg8/j;->a:Lg8/c;

    return-object p0
.end method

.method public static final synthetic b(Lg8/j;)Ly7/l;
    .locals 0

    iget-object p0, p0, Lg8/j;->b:Ly7/l;

    return-object p0
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TR;>;"
        }
    .end annotation

    new-instance v0, Lg8/j$a;

    invoke-direct {v0, p0}, Lg8/j$a;-><init>(Lg8/j;)V

    return-object v0
.end method
