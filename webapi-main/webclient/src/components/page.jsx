import Inventory from "./inventory";
import Profile from "./profile";

export default function Page() {
    return <div>
        <div className="flex justify-center p-4">
            <Profile/>
        </div>
        <Inventory/>
    </div>
}