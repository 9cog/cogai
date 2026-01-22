.class final synthetic Lr8/d$a;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr8/d;->d(Li8/o2;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1000
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/j;",
        "Ly7/p<",
        "Ljava/lang/Long;",
        "Lr8/f;",
        "Lr8/f;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Lr8/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lr8/d$a;

    invoke-direct {v0}, Lr8/d$a;-><init>()V

    sput-object v0, Lr8/d$a;->e:Lr8/d$a;

    return-void
.end method

.method constructor <init>()V
    .locals 6

    const-class v2, Lr8/e;

    const/4 v1, 0x2

    const-string v3, "createSegment"

    const-string v4, "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;"

    const/4 v5, 0x1

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/j;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final d(JLr8/f;)Lr8/f;
    .locals 0

    invoke-static {p1, p2, p3}, Lr8/e;->a(JLr8/f;)Lr8/f;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    check-cast p2, Lr8/f;

    invoke-virtual {p0, v0, v1, p2}, Lr8/d$a;->d(JLr8/f;)Lr8/f;

    move-result-object p1

    return-object p1
.end method
